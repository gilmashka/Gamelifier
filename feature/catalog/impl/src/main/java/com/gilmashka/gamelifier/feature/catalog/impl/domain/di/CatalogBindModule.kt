package com.gilmashka.gamelifier.feature.catalog.impl.domain.di

import com.gilmashka.gamelifier.feature.catalog.api.domain.repository.CatalogRepository
import com.gilmashka.gamelifier.feature.catalog.impl.data.network.CatalogApi
import com.gilmashka.gamelifier.feature.catalog.impl.data.repositoryimpl.CatalogRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.create
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class CatalogBindModule {
    @Binds
    abstract fun bindCatalogRepository(
        impl: CatalogRepositoryImpl,
    ): CatalogRepository

    companion object {

        @Provides
        @Singleton
        fun provideCatalogApi(retrofit: Retrofit): CatalogApi = retrofit.create()
    }
}