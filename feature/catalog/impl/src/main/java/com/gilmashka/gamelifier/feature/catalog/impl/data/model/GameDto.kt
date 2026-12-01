package com.gilmashka.gamelifier.feature.catalog.impl.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GameDto (
    val id: Int,
    val slug: String,
    val name: String,
    val released: String?,
    @SerialName("background_image")
    val backgroundImage: String?,
    val rating: Double?,
    val metacritic: Int?,
)