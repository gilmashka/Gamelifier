package com.gilmashka.gamelifier.feature.catalog.api.domain.usecase

import com.gilmashka.gamelifier.feature.catalog.api.domain.model.Genre
import com.gilmashka.gamelifier.feature.catalog.api.domain.repository.CatalogRepository
import javax.inject.Inject

class GetGenresUseCase @Inject constructor(
    private val repository: CatalogRepository
) {

    suspend operator fun invoke(): Result<List<Genre>> = repository.getGenres()
}