package com.gilmashka.gamelifier.feature.catalog.impl.data.mapper

import com.gilmashka.gamelifier.feature.catalog.api.domain.model.GamePreview
import com.gilmashka.gamelifier.feature.catalog.impl.data.model.GameDto

private const val DEFAULT_RATING_DOUBLE = 0.0
private const val DEFAULT_RATING_INT = 0

fun GameDto.toDomain(): GamePreview = GamePreview(
    id = id,
    slug = slug,
    name = name,
    released = released,
    backgroundImage = backgroundImage,
    rating = rating ?: DEFAULT_RATING_DOUBLE,
    metacritic = metacritic ?: DEFAULT_RATING_INT,
)

fun List<GameDto>.toDomain(): List<GamePreview> = map { it.toDomain() }
