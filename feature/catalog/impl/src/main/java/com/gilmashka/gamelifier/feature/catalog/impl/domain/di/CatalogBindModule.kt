package com.gilmashka.gamelifier.feature.catalog.impl.domain.di

import com.gilmashka.gamelifier.feature.catalog.api.domain.repository.CatalogRepository
import com.gilmashka.gamelifier.feature.catalog.impl.data.repositoryimpl.CatalogRepositoryImpl
import dagger.Binds

internal abstract class CatalogBindModule {
    @Binds
    abstract fun bindCatalogRepository(
        impl: CatalogRepositoryImpl,
    ): CatalogRepository
}