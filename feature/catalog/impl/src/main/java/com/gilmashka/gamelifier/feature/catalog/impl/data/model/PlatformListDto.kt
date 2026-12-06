package com.gilmashka.gamelifier.feature.catalog.impl.data.model

import kotlinx.serialization.Serializable

@Serializable
data class PlatformListDto(
    val results: List<PlatformDto>?
)
