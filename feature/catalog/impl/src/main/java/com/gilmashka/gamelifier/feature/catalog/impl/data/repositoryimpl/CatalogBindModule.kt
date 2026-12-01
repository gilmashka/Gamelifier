package com.gilmashka.gamelifier.feature.catalog.impl.data.repositoryimpl

import com.gilmashka.gamelifier.feature.catalog.api.domain.repository.CatalogRepository
import dagger.Binds

internal abstract class CatalogBindModule {
    @Binds
    abstract fun bindCatalogRepository(
        impl: CatalogRepositoryImpl,
    ): CatalogRepository
}