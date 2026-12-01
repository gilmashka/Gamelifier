package com.gilmashka.gamelifier.feature.catalog.impl.data.repositoryimpl

import com.gilmashka.gamelifier.feature.catalog.api.domain.model.DataResult
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.GamesPage
import com.gilmashka.gamelifier.feature.catalog.api.domain.repository.CatalogRepository
import com.gilmashka.gamelifier.feature.catalog.impl.data.mapper.toDomain
import com.gilmashka.gamelifier.feature.catalog.impl.data.network.CatalogApi
import kotlinx.serialization.SerializationException
import okio.IOException
import java.util.concurrent.CancellationException
import javax.inject.Inject

internal class CatalogRepositoryImpl @Inject constructor(
    private val api: CatalogApi
): CatalogRepository {


    override suspend fun getStartFeed(
        page: Int,
        pageSize: Int
    ): DataResult<GamesPage> =

        try {
            val response = api.getStartFeed(page, pageSize)

            if (response.isSuccessful) {
                val body = response.body()

                if (body != null) {
                    val pageData = GamesPage(
                        games = body.results.orEmpty().toDomain(),
                        hasNextPage = !body.next.isNullOrEmpty()
                    )

                    DataResult.Success(
                        pageData
                    )
                } else {
                    DataResult.UnknownError(IllegalStateException("Empty response body"))
                }
            } else {
                DataResult.ApiError(
                    code = response.code(),
                    message = response.message()
                )
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: IOException) {
            DataResult.NetworkError
        } catch (e: SerializationException) {
            DataResult.UnknownError(e)
        }
}
