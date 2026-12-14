package com.gilmashka.gamelifier.core.firebase.analytics

interface AnalyticsTracker {
    fun analyseScreenOpening(screenName: String)
    fun analyseEvent(eventName: String, eventParameters: Map<String, String> = emptyMap())
}