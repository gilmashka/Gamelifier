package com.gilmashka.gamelifier.core.firebase.crashlytics

interface CrashlyticsTracker {
    fun log(message: String)
    fun recordException(throwable: Throwable)
}