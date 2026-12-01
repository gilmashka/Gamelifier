package com.gilmashka.gamelifier.feature.catalog.api.domain.model

data class GamesPage(
    val games: List<GamePreview>,
    val hasNextPage: Boolean,
)