package com.gilmashka.gamelifier.feature.game.api.domain.model

data class GameDetails(
    val id: Int,
    val name: String,
    val released: String?,
    val description: String?,
    val metacritic: Int?,
    val rating: Double?,
    val backgroundImage: String?,
    val additionalBackgroundImage: String?,
    val platforms: List<PlatformForGame>,
    val screenshots: List<String>
)
