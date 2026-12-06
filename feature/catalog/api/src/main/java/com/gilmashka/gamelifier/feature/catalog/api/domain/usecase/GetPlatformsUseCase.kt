package com.gilmashka.gamelifier.feature.catalog.api.domain.usecase

import com.gilmashka.gamelifier.feature.catalog.api.domain.model.Platform
import com.gilmashka.gamelifier.feature.catalog.api.domain.repository.CatalogRepository
import javax.inject.Inject

class GetPlatformsUseCase @Inject constructor(
    private val repository: CatalogRepository
) {
    suspend operator fun invoke(): Result<List<Platform>> = repository.getPlatforms()
}