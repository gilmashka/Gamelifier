package com.gilmashka.gamelifier.feature.catalog.impl.data.model

import kotlinx.serialization.Serializable

@Serializable
data class GenreListDto(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<GenreDto>?
)
