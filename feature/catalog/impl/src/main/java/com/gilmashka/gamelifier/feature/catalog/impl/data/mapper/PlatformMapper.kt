package com.gilmashka.gamelifier.feature.catalog.impl.data.mapper

import com.gilmashka.gamelifier.feature.catalog.api.domain.model.Platform
import com.gilmashka.gamelifier.feature.catalog.impl.data.model.PlatformDto

private const val DEFAULT_PLATFORM_GAMES_COUNT = 0

private fun PlatformDto.toDomain(): Platform = Platform(
    id = id,
    name = name,
    gamesCount = gamesCount ?: DEFAULT_PLATFORM_GAMES_COUNT
)

fun List<PlatformDto>.toDomain(): List<Platform> = map { it.toDomain() }