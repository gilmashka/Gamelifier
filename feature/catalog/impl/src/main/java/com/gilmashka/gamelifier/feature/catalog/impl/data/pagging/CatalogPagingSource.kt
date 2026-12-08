package com.gilmashka.gamelifier.feature.catalog.impl.data.pagging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.GamePreview
import com.gilmashka.gamelifier.feature.catalog.impl.data.mapper.toDomain
import com.gilmashka.gamelifier.feature.catalog.impl.data.network.CatalogApi
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.SerializationException
import okio.IOException
import retrofit2.HttpException

internal class CatalogPagingSource(
    private val query: String? = null,
    private val genreId: String? = null,
    private val platformId: String? = null,
    private val ordering: String,
    private val api: CatalogApi,

): PagingSource<Int, GamePreview>() {

    override fun getRefreshKey(state: PagingState<Int, GamePreview>): Int? {
        val anchorPosition = state.anchorPosition ?: return null
        val closestPage = state.closestPageToPosition(anchorPosition)
        return closestPage?.prevKey?.plus(1) ?: closestPage?.nextKey?.minus(1)
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, GamePreview> {
        val page = params.key ?: 1

        return try {
            val response = api.getStartFeed(
                page = page,
                pageSize = params.loadSize,
                query = query,
                genreId = genreId,
                platformId = platformId,
                ordering = ordering
            )
            val body = response.body()

            if (response.isSuccessful && body != null) {
                val games = body.results.orEmpty().toDomain()
                LoadResult.Page(
                    data = games,
                    prevKey = if (page == 1) null else page -1,
                    nextKey = if (body.next != null) page +1 else null
                )
            } else {
                LoadResult.Error(HttpException(response))
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: IOException) {
            LoadResult.Error(e)
        } catch (e: SerializationException) {
            LoadResult.Error(e)
        }
    }
}