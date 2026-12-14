package com.gilmashka.gamelifier.core.firebase.crashlytics

import com.google.firebase.crashlytics.FirebaseCrashlytics
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class CrashlyticsModule {

    @Binds
    abstract fun bindCrashlyticsTracker(
        impl: FirebaseCrashlyticsTracker
    ): CrashlyticsTracker
}

@Module
@InstallIn(SingletonComponent::class)
object FirebaseCrashlyticsModule {

    @Provides
    @Singleton
    fun provideFirebaseCrashlytics(): FirebaseCrashlytics =
        FirebaseCrashlytics.getInstance()
}