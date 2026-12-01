package com.gilmashka.gamelifier.feature.catalog.impl.data.network

import com.gilmashka.gamelifier.feature.catalog.impl.data.model.FeedDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

internal interface CatalogApi {

    @GET("games")
    suspend fun getStartFeed(
        @Query(value = "page") page: Int,
        @Query(value = "page_size") pageSize: Int = DEFAULT_PAGE_SIZE,
        @Query(value = "ordering") ordering: String = DEFAULT_ORDERING
    ): Response<FeedDto>

    companion object {
        const val DEFAULT_PAGE_SIZE = 15
        const val DEFAULT_ORDERING = "-metacritic"
    }
}