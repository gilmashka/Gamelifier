package com.gilmashka.gamelifier.feature.catalog.api.domain.repository

import com.gilmashka.gamelifier.feature.catalog.api.domain.model.DataResult
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.GamePreview
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.GamesPage

interface CatalogRepository {

    suspend fun getStartFeed(
        page: Int,
        pageSize: Int
    ): DataResult<GamesPage>
}