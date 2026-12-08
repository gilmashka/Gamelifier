package com.gilmashka.gamelifier.feature.game.impl.data.mapper

import com.gilmashka.gamelifier.feature.game.api.domain.model.GameDetails
import com.gilmashka.gamelifier.feature.game.api.domain.model.PlatformForGame
import com.gilmashka.gamelifier.feature.game.impl.data.model.GameDetailsDto
import com.gilmashka.gamelifier.feature.game.impl.data.model.GameScreenshotsResponseDto
import com.gilmashka.gamelifier.feature.game.impl.data.model.PlatformWrapperDto

internal fun GameDetailsDto.toDomain(screenshotsDto: GameScreenshotsResponseDto): GameDetails =
    GameDetails(
        id = this.id,
        name = this.name,
        description = this.description,
        released = this.released,
        metacritic = this.metacritic,
        rating = this.rating,
        backgroundImage = this.backgroundImage,
        additionalBackgroundImage = this.additionalBackgroundImage,
        platforms = this.platforms.toDomain(),
        screenshots = screenshotsDto.toDomain()
    )

private fun GameScreenshotsResponseDto?.toDomain(): List<String> {
    return if (this?.screenshots.isNullOrEmpty()) {
        emptyList()
    } else {
        this.screenshots.map { screenshot ->
            screenshot.image
        }
    }
}

private fun PlatformWrapperDto.toDomain(): PlatformForGame {
    return PlatformForGame(
        platformName = this.platformDto.name,
        releasedAt = this.releasedAt,
        minRequirements = this.requirementsDto?.minimum,
        recommendedRequirements = this.requirementsDto?.recommended
    )
}

private fun List<PlatformWrapperDto>?.toDomain(): List<PlatformForGame> {
    return this?.map { platform ->
        platform.toDomain()
    } ?: emptyList()
}

