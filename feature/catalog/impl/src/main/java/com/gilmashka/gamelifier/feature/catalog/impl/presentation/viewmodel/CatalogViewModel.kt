package com.gilmashka.gamelifier.feature.catalog.impl.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.gilmashka.gamelifier.core.firebase.analytics.AnalyticsTracker
import com.gilmashka.gamelifier.core.firebase.crashlytics.CrashlyticsTracker
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.GamePreview
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.Ordering
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.OrderingDirection
import com.gilmashka.gamelifier.feature.catalog.api.domain.usecase.GetGenresUseCase
import com.gilmashka.gamelifier.feature.catalog.api.domain.usecase.GetPlatformsUseCase
import com.gilmashka.gamelifier.feature.catalog.api.domain.usecase.GetStartFeedUseCase
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.model.CatalogEffect
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.model.CatalogEffect.NavigateToDetails
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.model.CatalogEffect.ShowMessage
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.model.CatalogIntent
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.model.CatalogState
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.model.GenreStateCurrent
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.model.PlatformsStateCurrent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@HiltViewModel
class CatalogViewModel @Inject constructor(
    private val analyticsTracker: AnalyticsTracker,
    private val crashlyticsTracker: CrashlyticsTracker,
    getStartFeedUseCase: GetStartFeedUseCase,
    private val getGenresUseCase: GetGenresUseCase,
    private val getPlatformsUseCase: GetPlatformsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(CatalogState())
    val state: StateFlow<CatalogState> = _state.asStateFlow()

    private val _effect = Channel<CatalogEffect>(Channel.BUFFERED)
    val effect: Flow<CatalogEffect> = _effect.receiveAsFlow()

    @OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
    val feedFlow: Flow<PagingData<GamePreview>> = _state.map { value ->
        FeedFilterParams(
            query = value.query.trim().takeIf { it.isNotEmpty() },
            genreId = value.currentGenre?.id?.toString(),
            platformId = value.currentPlatform?.id?.toString(),
            ordering = Ordering(
                type = value.orderingType,
                direction = value.orderingDirection
            )
        )
    }
        .distinctUntilChanged()
        .debounce(500.milliseconds)
        .flatMapLatest { params ->
            getStartFeedUseCase(
                query = params.query,
                genreId = params.genreId,
                platformId = params.platformId,
                ordering = params.ordering
            )
        }
        .cachedIn(viewModelScope)

    init {
        analyticsTracker.analyseScreenOpening(screenName = "CATALOG")
        loadFilters()
    }
    fun onIntent(intent: CatalogIntent) {
        when (intent) {
            is CatalogIntent.GameClicked -> {
                viewModelScope.launch {
                    _effect.send(NavigateToDetails(intent.gameId))
                }
            }

            is CatalogIntent.GenreClicked -> {
                _state.update { it.copy(currentGenre = intent.genre) }
                analyticsTracker.analyseEvent(
                    eventName = "catalog_filter",
                    eventParameters = mapOf(
                        "filter_type" to "genre",
                        "value" to (_state.value.currentGenre?.name ?: "ANY")
                    )
                )
            }
            is CatalogIntent.PlatformClicked -> {
                _state.update { it.copy(currentPlatform = intent.platform) }
                analyticsTracker.analyseEvent(
                    eventName = "catalog_filter",
                    eventParameters = mapOf(
                        "filter_type" to "platform",
                        "value" to (_state.value.currentPlatform?.name ?: "ANY")
                    )
                )
            }
            is CatalogIntent.SearchInput -> {
                if (searchQueryUpdater(intent.query)) {
                    _state.update { it.copy(query = intent.query) }
                } else {
                    viewModelScope.launch {
                        _effect.send(ShowMessage(message = "Search query too long"))
                    }
                }
            }

            CatalogIntent.OrderingDirectionToggle -> {
                if (_state.value.orderingDirection == OrderingDirection.ASC) {
                    _state.update { it.copy(orderingDirection = OrderingDirection.DESC) }
                } else {
                    _state.update { it.copy(orderingDirection = OrderingDirection.ASC) }
                }
            }
            is CatalogIntent.OrderingTypeClicked -> {
                _state.update { it.copy(orderingType = intent.type) }
                analyticsTracker.analyseEvent(
                    eventName = "catalog_sort",
                    eventParameters = mapOf(
                        "sort_type" to _state.value.orderingType.name,
                        "value" to _state.value.orderingDirection.name
                    )
                )
            }

            CatalogIntent.RefreshGenres -> {
                loadGenres()
            }
            CatalogIntent.RefreshPlatforms -> {
                loadPlatforms()
            }
        }
    }

    private fun loadFilters() {
        loadGenres()
        loadPlatforms()
    }

    private fun loadGenres() {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    genreState = GenreStateCurrent.Loading
                )
            }

            getGenresUseCase().fold(
                onSuccess = { genres ->
                    _state.update {
                        it.copy(
                            genreState = GenreStateCurrent.Content(genres = genres)
                        )
                    }
                },
                onFailure = { throwable ->
                    _state.update {
                        it.copy(
                            genreState = GenreStateCurrent.Error(message = throwable::class.simpleName ?: "Unknown genre load error")
                        )
                    }
                    crashlyticsTracker.log(message = "Genre load fail")
                }
            )
        }
    }

    private fun loadPlatforms() {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    platformState = PlatformsStateCurrent.Loading
                )
            }

            getPlatformsUseCase().fold(
                onSuccess = { platforms ->
                    _state.update {
                        it.copy(
                            platformState = PlatformsStateCurrent.Content(platforms = platforms)
                        )
                    }
                },
                onFailure = { throwable ->
                    _state.update {
                        it.copy(
                            platformState = PlatformsStateCurrent.Error(message = throwable::class.simpleName ?: "Unknown platforms load error")
                        )
                    }
                    crashlyticsTracker.log(message = "Platform load fail")
                }
            )
        }
    }

    private fun searchQueryUpdater(text: String): Boolean {
        return text.length <= 30
    }

    private data class FeedFilterParams(
        val query: String? = null,
        val genreId: String? = null,
        val platformId: String? = null,
        val ordering: Ordering
    )
}