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
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CatalogViewModel @Inject constructor(
    private val getStartFeedUseCase: GetStartFeedUseCase,
    private val getGenresUseCase: GetGenresUseCase,
    private val getPlatformsUseCase: GetPlatformsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(CatalogState())
    val state: StateFlow<CatalogState> = _state.asStateFlow()

    private val _effect = Channel<CatalogEffect>(Channel.BUFFERED)
    val effect: Flow<CatalogEffect> = _effect.receiveAsFlow()

    val feedFlow: Flow<PagingData<GamePreview>> = getStartFeedUseCase()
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

            is CatalogIntent.GenreClicked -> TODO()
            is CatalogIntent.PlatformClicked -> TODO()
            is CatalogIntent.SearchInput -> TODO()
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
                _effect.send(CatalogEffect.ShowMessage("Couldn't load filter lists"))
            }
        }
    }
}