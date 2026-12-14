package com.gilmashka.gamelifier.core.firebase.crashlytics

import com.google.firebase.crashlytics.FirebaseCrashlytics
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirebaseCrashlyticsTracker @Inject constructor(
    private val crashlytics: FirebaseCrashlytics
) : CrashlyticsTracker {

    override fun log(message: String) {
        crashlytics.log(message)
    }

    override fun recordException(throwable: Throwable) {
        crashlytics.recordException(throwable)
    }
}