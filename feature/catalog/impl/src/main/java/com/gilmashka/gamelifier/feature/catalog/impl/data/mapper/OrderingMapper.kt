package com.gilmashka.gamelifier.feature.catalog.impl.data.mapper

import com.gilmashka.gamelifier.feature.catalog.api.domain.model.Ordering
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.OrderingDirection
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.OrderingType

fun Ordering.toData(): String {
    val direction: String = if (this.direction == OrderingDirection.DESC) "-" else ""
    val type: String = when (this.type) {
        OrderingType.METACRITIC -> "metacritic"
        OrderingType.RATING -> "rating"
        OrderingType.POPULARITY -> "added"
        OrderingType.RELEASED -> "released"
        OrderingType.NAME -> "name"
    }
    return (direction + type).trim()
}