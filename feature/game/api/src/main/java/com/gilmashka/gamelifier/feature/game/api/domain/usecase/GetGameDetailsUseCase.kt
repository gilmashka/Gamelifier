package com.gilmashka.gamelifier.feature.game.api.domain.usecase

import com.gilmashka.gamelifier.feature.game.api.domain.model.GameDetails
import com.gilmashka.gamelifier.feature.game.api.domain.repository.GameRepository
import javax.inject.Inject

class GetGameDetailsUseCase  @Inject constructor(
    private val repository: GameRepository
){
    suspend operator fun invoke (id: Int): Result<GameDetails> = repository.getGameDetails(id)
}