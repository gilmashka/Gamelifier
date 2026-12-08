package com.gilmashka.gamelifier.feature.catalog.impl.data.repositoryimpl

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.GamePreview
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.Genre
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.Ordering
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.Platform
import com.gilmashka.gamelifier.feature.catalog.api.domain.repository.CatalogRepository
import com.gilmashka.gamelifier.feature.catalog.impl.data.mapper.toData
import com.gilmashka.gamelifier.feature.catalog.impl.data.mapper.toDomain
import com.gilmashka.gamelifier.feature.catalog.impl.data.network.CatalogApi
import com.gilmashka.gamelifier.feature.catalog.impl.data.pagging.CatalogPagingSource
import com.gilmashka.network.safeCall
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


internal class CatalogRepositoryImpl @Inject constructor(
    private val api: CatalogApi
): CatalogRepository {


    override fun getStartFeed(
        genreId: String? ,
        platformId: String?,
        query: String?,
        ordering: Ordering
    ): Flow<PagingData<GamePreview>> =
        Pager(
            config = PagingConfig(
                pageSize = CatalogApi.DEFAULT_PAGE_SIZE,
                initialLoadSize = CatalogApi.DEFAULT_PAGE_SIZE,
                prefetchDistance = 5
            ),
            pagingSourceFactory = { CatalogPagingSource(
                api = api,
                query = query,
                genreId = genreId,
                platformId = platformId,
                ordering = ordering.toData()
                ) }
        ).flow

    override suspend fun getGenres(): Result<List<Genre>> {
        return safeCall {
            val results = api.getGenres().results
            check(!results.isNullOrEmpty()) {
                "Genres list is empty"
            }
            results.toDomain()
        }
    }


    override suspend fun getPlatforms(): Result<List<Platform>> {
       return safeCall {
           val results = api.getPlatforms().results
           check(!results.isNullOrEmpty()) {
               "Platforms list is empty"
           }
           results.toDomain()
       }
    }
}

