package com.gilmashka.gamelifier.feature.catalog.api.domain.model

enum class OrderingType(
    val uiTitle: String
) {
    METACRITIC(
        "Metacritic rating"
    ),
    RATING(
        "RAWG rating"
    ),
    POPULARITY(
        "Popularity"
    ),
    RELEASED(
        "Date"
    ),
    NAME(
        "Name"
    )
}

enum class OrderingDirection {
    ASC,
    DESC
}

data class Ordering(
    val type: OrderingType,
    val direction: OrderingDirection
)