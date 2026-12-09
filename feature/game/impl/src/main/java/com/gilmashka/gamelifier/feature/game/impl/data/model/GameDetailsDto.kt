package com.gilmashka.gamelifier.feature.game.impl.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GameDetailsDto(
    val id: Int,
    val name: String,
    @SerialName("description_raw")
    val description: String,
    val metacritic: Int?,
    val released: String?,
    @SerialName("background_image")
    val backgroundImage: String?,
    @SerialName("background_image_additional")
    val additionalBackgroundImage: String?,
    val rating: Double?,
    @SerialName("screenshots_count")
    val screenshotsCount: Int?,
    @SerialName("platforms")
    val platforms: List<PlatformWrapperDto>?
)