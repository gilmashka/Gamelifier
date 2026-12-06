package com.gilmashka.gamelifier.feature.catalog.impl.data.mapper

import com.gilmashka.gamelifier.feature.catalog.api.domain.model.Genre
import com.gilmashka.gamelifier.feature.catalog.impl.data.model.GenreDto

private const val DEFAULT_GENRE_GAMES_COUNT = 0
private fun GenreDto.toDomain(): Genre = Genre(
    id = id,
    name = name,
    gamesCount = gamesCount?: DEFAULT_GENRE_GAMES_COUNT
)

fun List<GenreDto>.toDomain(): List<Genre> = map { it.toDomain() }