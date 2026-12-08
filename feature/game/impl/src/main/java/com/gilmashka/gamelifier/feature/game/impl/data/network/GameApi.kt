package com.gilmashka.gamelifier.feature.game.impl.data.network

import com.gilmashka.gamelifier.feature.game.impl.data.model.GameDetailsDto
import com.gilmashka.gamelifier.feature.game.impl.data.model.GameScreenshotsResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface GameApi {

    @GET("games/{id}")
    suspend fun getGameDetails(
        @Path(value = "id") id: Int
    ): GameDetailsDto

    @GET("games/{game_pk}/screenshots")
    suspend fun getGameScreenshots(
        @Path(value = "game_pk") id: Int,
        @Query(value = "page") page: Int = DEFAULT_PAGE,
        @Query(value = "page_size") pageSize: Int = DEFAULT_PAGE_SIZE
    ): GameScreenshotsResponseDto

    companion object {
        const val DEFAULT_PAGE = 1
        const val DEFAULT_PAGE_SIZE = 7
    }
}