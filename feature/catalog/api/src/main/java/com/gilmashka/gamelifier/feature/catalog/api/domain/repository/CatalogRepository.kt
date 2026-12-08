package com.gilmashka.gamelifier.feature.catalog.api.domain.repository

import androidx.paging.PagingData
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.GamePreview
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.Genre
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.Ordering
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.Platform
import kotlinx.coroutines.flow.Flow

interface CatalogRepository {

    fun getStartFeed(
        genreId: String? = null,
        platformId: String? = null,
        query: String? = null,
        ordering: Ordering
    ): Flow<PagingData<GamePreview>>

    suspend fun getGenres(): Result<List<Genre>>

    suspend fun getPlatforms(): Result<List<Platform>>
}