package com.gilmashka.gamelifier.feature.game.impl.domain.di

import com.gilmashka.gamelifier.feature.game.api.domain.repository.GameRepository
import com.gilmashka.gamelifier.feature.game.impl.data.network.GameApi
import com.gilmashka.gamelifier.feature.game.impl.data.repositoryimpl.GameRepositoryImpl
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
internal abstract class GameBindModule {
    @Binds
    abstract fun bindGameRepository(
        impl: GameRepositoryImpl
    ): GameRepository

    companion object {
        @Provides
        @Singleton
        fun provideGameApi(retrofit: Retrofit): GameApi = retrofit.create()
    }

}