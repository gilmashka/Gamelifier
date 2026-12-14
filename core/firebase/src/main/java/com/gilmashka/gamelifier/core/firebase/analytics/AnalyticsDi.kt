package com.gilmashka.gamelifier.core.firebase.analytics

import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.ktx.analytics
import com.google.firebase.ktx.Firebase
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoSet
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AnalyticsBindingModule {

    @Binds
    @IntoSet
    abstract fun bindFirebaseTracker(impl: FirebaseAnalyticsTracker): AnalyticsTracker

    @Binds
    @IntoSet
    abstract fun bindLoggingTracker(impl: LoggingAnalyticsTracker): AnalyticsTracker

    @Binds
    @Singleton
    abstract fun bindAnalyticsTracker(impl: CompositeAnalyticsTracker): AnalyticsTracker
}

@Module
@InstallIn(SingletonComponent::class)
object FirebaseAnalyticsModule {

    @Provides
    @Singleton
    fun provideFirebaseAnalytics(): FirebaseAnalytics = Firebase.analytics
}