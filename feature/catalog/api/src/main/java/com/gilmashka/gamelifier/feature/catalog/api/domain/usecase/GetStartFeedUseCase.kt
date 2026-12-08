package com.gilmashka.gamelifier.feature.catalog.api.domain.usecase

import androidx.paging.PagingData
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.GamePreview
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.Ordering
import com.gilmashka.gamelifier.feature.catalog.api.domain.repository.CatalogRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetStartFeedUseCase @Inject constructor(
    private val repository: CatalogRepository,
) {
    operator fun invoke(
        query: String?,
        genreId: String?,
        platformId: String?,
        ordering: Ordering
    ): Flow<PagingData<GamePreview>> = repository.getStartFeed(
        query = query,
        genreId = genreId,
        platformId = platformId,
        ordering = ordering
    )
}