package com.gilmashka.gamelifier.feature.catalog.impl.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PlatformDto(
    val id: Int,
    val slug: String?,
    val name: String,
    @SerialName("games_count")
    val gamesCount: Int?
)
