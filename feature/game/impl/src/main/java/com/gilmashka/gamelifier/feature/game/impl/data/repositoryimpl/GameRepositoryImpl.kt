package com.gilmashka.gamelifier.feature.game.impl.data.repositoryimpl

import com.gilmashka.gamelifier.feature.game.api.domain.model.GameDetails
import com.gilmashka.gamelifier.feature.game.api.domain.repository.GameRepository
import com.gilmashka.gamelifier.feature.game.impl.data.mapper.toDomain
import com.gilmashka.gamelifier.feature.game.impl.data.network.GameApi
import com.gilmashka.network.safeCall
import kotlinx.coroutines.async
import kotlinx.coroutines.supervisorScope
import javax.inject.Inject

class GameRepositoryImpl @Inject constructor(
    private val api: GameApi
): GameRepository {

    override suspend fun getGameDetails(id: Int): Result<GameDetails> {
        return supervisorScope {
            val detailsDiffered = async { safeCall {
                    api.getGameDetails(id)
                }
            }
            val screenshotsDiffered = async {
                safeCall {
                    api.getGameScreenshots(id)
                }
            }

            val detailsResult = detailsDiffered.await()
            val screenshots = screenshotsDiffered.await().getOrNull().toDomain()

            safeCall {
                val detailsDto = detailsResult.getOrThrow()
                detailsDto.toDomain(screenshots)
            }
        }
    }
}