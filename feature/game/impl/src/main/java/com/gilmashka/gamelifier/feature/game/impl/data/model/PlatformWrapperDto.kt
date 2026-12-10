package com.gilmashka.gamelifier.feature.game.impl.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PlatformWrapperDto(
    @SerialName("platform")
    val platformDto: PlatformDto,
    @SerialName("requirements")
    val requirementsDto: RequirementsDto?,
    @SerialName("released_at")
    val releasedAt: String?
)

@Serializable
data class PlatformDto(
    val id: Int,
    val name: String
)

@Serializable
data class RequirementsDto(
    val minimum: String? = null,
    val recommended: String? = null
)
