package com.gilmashka.gamelifier.feature.catalog.api.domain.repository

import androidx.paging.PagingData
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.GamePreview
import kotlinx.coroutines.flow.Flow

interface CatalogRepository {

    suspend fun getStartFeed(): Flow<PagingData<GamePreview>>
}