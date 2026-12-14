package com.gilmashka.gamelifier.feature.game.impl.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gilmashka.gamelifier.core.firebase.analytics.AnalyticsTracker
import com.gilmashka.gamelifier.feature.game.api.domain.usecase.GetGameDetailsUseCase
import com.gilmashka.gamelifier.feature.game.impl.presentation.model.GameEffect
import com.gilmashka.gamelifier.feature.game.impl.presentation.model.GameIntent
import com.gilmashka.gamelifier.feature.game.impl.presentation.model.GameState
import com.gilmashka.gamelifier.feature.game.impl.presentation.model.GameStateCurrent
import dagger.hilt.android.lifecycle.HiltViewModel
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
class GameViewModel @Inject constructor(
    analyticsTracker: AnalyticsTracker,
    private val getGameDetailsUseCase: GetGameDetailsUseCase,
    savedStateHandle: SavedStateHandle,
): ViewModel() {

    private val _state: MutableStateFlow<GameState> = MutableStateFlow<GameState>(value = GameState(
        currentGameId = checkNotNull(savedStateHandle["gameId"])
    ))
    val state: StateFlow<GameState> = _state.asStateFlow()

    private val _effect: Channel<GameEffect> = Channel<GameEffect>(Channel.BUFFERED)
    val effect: Flow<GameEffect> = _effect.receiveAsFlow()

    init {
        analyticsTracker.analyseScreenOpening(screenName = "GAME_DETAILS")
        loadGameDetails()
    }

    fun onIntent(intent: GameIntent) {
        when (intent) {
            GameIntent.BackToCatalog -> {
                viewModelScope.launch {
                    _effect.send(GameEffect.BackToCatalog)
                }
            }
            GameIntent.RefreshPage -> {
                loadGameDetails()
            }
        }
    }

    private fun loadGameDetails() {
        viewModelScope.launch {
            _state.update { it.copy(current = GameStateCurrent.Loading) }

            getGameDetailsUseCase(_state.value.currentGameId).fold(
                onSuccess = { game ->
                    _state.update {
                        it.copy(current = GameStateCurrent.Content(game = game))
                    }
                },
                onFailure = { error ->
                    val errorMessage = "Couldn't load game details: ${error.localizedMessage ?: error::class.simpleName}"
                    _state.update {
                        it.copy(current = GameStateCurrent.Error(message = errorMessage))
                    }
                }
            )
        }
    }
}