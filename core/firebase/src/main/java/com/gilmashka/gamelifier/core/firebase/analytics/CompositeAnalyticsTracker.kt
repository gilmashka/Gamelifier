package com.gilmashka.gamelifier.core.firebase.analytics

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CompositeAnalyticsTracker @Inject constructor(
    private val trackers: Set<@JvmSuppressWildcards AnalyticsTracker>
) : AnalyticsTracker {

    override fun analyseScreenOpening(screenName: String) {
        trackers.forEach { it.analyseScreenOpening(screenName) }
    }

    override fun analyseEvent(
        eventName: String,
        eventParameters: Map<String, String>
    ) {
        trackers.forEach { it.analyseEvent(eventName, eventParameters) }
    }
}