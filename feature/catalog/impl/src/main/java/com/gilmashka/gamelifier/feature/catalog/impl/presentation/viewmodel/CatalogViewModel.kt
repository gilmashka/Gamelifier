package com.gilmashka.gamelifier.feature.catalog.impl.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.GamePreview
import com.gilmashka.gamelifier.feature.catalog.api.domain.usecase.GetGenresUseCase
import com.gilmashka.gamelifier.feature.catalog.api.domain.usecase.GetPlatformsUseCase
import com.gilmashka.gamelifier.feature.catalog.api.domain.usecase.GetStartFeedUseCase
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.model.CatalogEffect
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.model.CatalogEffect.*
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.model.CatalogIntent
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.model.CatalogState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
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
    getStartFeedUseCase: GetStartFeedUseCase,
    private val getGenresUseCase: GetGenresUseCase,
    private val getPlatformsUseCase: GetPlatformsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(CatalogState())
    val state: StateFlow<CatalogState> = _state.asStateFlow()

    private val _effect = Channel<CatalogEffect>(Channel.BUFFERED)
    val effect: Flow<CatalogEffect> = _effect.receiveAsFlow()

    val feedFlow: Flow<PagingData<GamePreview>> = _state.map { value ->
        FeedFilterParams(
            query = value.query.trim().takeIf { it.isNotEmpty() },
            genreId = value.currentGenre?.id?.toString(),
            platformId = value.currentPlatform?.id?.toString()
        )
    }
        .distinctUntilChanged()
        .debounce(500.milliseconds)
        .flatMapLatest { params ->
            getStartFeedUseCase(
                query = params.query,
                genreId = params.genreId,
                platformId = params.platformId
            )
        }
        .cachedIn(viewModelScope)

    init {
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
                _state.update { currentState ->
                    currentState.copy(currentGenre = intent.genre)
                }
            }
            is CatalogIntent.PlatformClicked -> {
                _state.update { currentState ->
                    currentState.copy(currentPlatform = intent.platform)
                }
            }
            is CatalogIntent.SearchInput -> {
                if (searchQueryUpdater(intent.query)) {
                    _state.update { currentState ->
                        currentState.copy(query = intent.query)
                    }
                } else {
                    viewModelScope.launch {
                        _effect.send(ShowMessage(message = "Search query too long"))
                    }
                }
            }
        }
    }

    fun loadFilters() {
        viewModelScope.launch {
            val genresDeferred = async {
                getGenresUseCase()
            }
            val platformsDeferred = async {
                getPlatformsUseCase()
            }

            val genresResult = genresDeferred.await()
            val platformsResult = platformsDeferred.await()

            _state.update { currentState ->
                currentState.copy(
                    genres = genresResult.getOrNull() ?: currentState.genres,
                    platforms = platformsResult.getOrNull() ?: currentState.platforms
                )
            }

            val error = genresResult.exceptionOrNull() ?: platformsResult.exceptionOrNull()
            if (error != null) {
                _effect.send(ShowMessage("Couldn't load filter lists"))
            }
        }
    }

    private fun searchQueryUpdater(text: String): Boolean {
        return text.length <= 25
    }

    private data class FeedFilterParams(
        val query: String? = null,
        val genreId: String? = null,
        val platformId: String? = null
    )
}