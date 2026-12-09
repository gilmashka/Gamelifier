package com.gilmashka.gamelifier.feature.game.api.domain.repository

import com.gilmashka.gamelifier.feature.game.api.domain.model.GameDetails

interface GameRepository {

    suspend fun getGameDetails(id: Int): Result<GameDetails>
}