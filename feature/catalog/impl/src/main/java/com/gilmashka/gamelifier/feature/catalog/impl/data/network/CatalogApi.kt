package com.gilmashka.gamelifier.feature.catalog.impl.data.network

import com.gilmashka.gamelifier.feature.catalog.impl.data.model.FeedDto
import com.gilmashka.gamelifier.feature.catalog.impl.data.model.GenreListDto
import com.gilmashka.gamelifier.feature.catalog.impl.data.model.PlatformListDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

internal interface CatalogApi {

    @GET("games")
    suspend fun getStartFeed(
        @Query(value = "page") page: Int,
        @Query(value = "page_size") pageSize: Int = DEFAULT_PAGE_SIZE,
        @Query(value = "ordering") ordering: String,
        @Query(value = "genres") genreId: String? = null,
        @Query(value = "platforms") platformId: String? = null,
        @Query(value = "search") query: String? = null,
        @Query("metacritic") metacritic: String? = DEFAULT_CONSTRAINT,
        @Query("search_precise") accurateSearch: Boolean = DEFAULT_SEARCH_ACCURACY
    ): Response<FeedDto>

    @GET("genres")
    suspend fun getGenres(
        @Query("ordering") ordering: String = DEFAULT_PLATFORM_AND_GENRES_ORDERING,
        @Query(value = "page_size") pageSize: Int = DEFAULT_PLATFORM_AND_GENRES_PAGE_SIZE
    ): GenreListDto

    @GET("platforms")
    suspend fun getPlatforms(
        @Query("ordering") ordering: String = DEFAULT_PLATFORM_AND_GENRES_ORDERING,
        @Query(value = "page_size") pageSize: Int = DEFAULT_PLATFORM_AND_GENRES_PAGE_SIZE
    ): PlatformListDto


    companion object {
        const val DEFAULT_PAGE_SIZE = 15
        const val DEFAULT_ORDERING = "-added"
        const val DEFAULT_PLATFORM_AND_GENRES_ORDERING = "-games_count"
        const val DEFAULT_PLATFORM_AND_GENRES_PAGE_SIZE = 50
        const val DEFAULT_CONSTRAINT = "1,100"

        const val DEFAULT_SEARCH_ACCURACY = true
    }
}