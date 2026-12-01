package com.gilmashka.gamelifier.feature.catalog.api.domain.model

data class GamePreview (
    val id: Int,
    val slug: String,
    val name: String,
    val released: String?,
    val backgroundImage: String?,
    val rating: Double,
    val metacritic: Int,

)