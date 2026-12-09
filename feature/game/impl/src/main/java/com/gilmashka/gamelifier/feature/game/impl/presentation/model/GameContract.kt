package com.gilmashka.gamelifier.feature.game.impl.presentation.model

import com.gilmashka.gamelifier.feature.game.api.domain.model.GameDetails

data class GameState (
    val currentGameId: Int,
    val current: GameStateCurrent = GameStateCurrent.Loading
)

sealed interface GameStateCurrent {
    data class Content (val game: GameDetails): GameStateCurrent
    data class Error(val message: String): GameStateCurrent
    data object Loading: GameStateCurrent
}

sealed interface GameIntent {
    data object BackToCatalog: GameIntent
    data object RefreshPage: GameIntent
}

sealed interface GameEffect {
    data class ShowMessage (val message: String): GameEffect
    data object BackToCatalog: GameEffect
}