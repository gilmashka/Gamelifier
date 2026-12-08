package com.gilmashka.gamelifier.feature.game.api.domain.model

data class PlatformForGame(
    val platformName: String,
    val releasedAt: String?,
    val minRequirements: String?,
    val recommendedRequirements: String?
)
