package com.gilmashka.gamelifier.feature.catalog.impl.data.repositoryimpl

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.GamePreview
import com.gilmashka.gamelifier.feature.catalog.api.domain.repository.CatalogRepository
import com.gilmashka.gamelifier.feature.catalog.impl.data.network.CatalogApi
import com.gilmashka.gamelifier.feature.catalog.impl.data.pagging.CatalogPagingSource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

internal class CatalogRepositoryImpl @Inject constructor(
    private val api: CatalogApi
): CatalogRepository {


    override suspend fun getStartFeed(): Flow<PagingData<GamePreview>> =
        Pager(
            config = PagingConfig(
                pageSize = CatalogApi.DEFAULT_PAGE_SIZE,
                initialLoadSize = CatalogApi.DEFAULT_PAGE_SIZE,
                prefetchDistance = 5
            ),
            pagingSourceFactory = { CatalogPagingSource(api) }
        ).flow
}

