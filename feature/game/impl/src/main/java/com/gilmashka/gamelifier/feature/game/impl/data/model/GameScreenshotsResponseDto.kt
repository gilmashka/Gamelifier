package com.gilmashka.gamelifier.feature.game.impl.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GameScreenshotsResponseDto(
    val count: Int?,
    @SerialName("results")
    val screenshots: List<GameScreenshotDto>?
)