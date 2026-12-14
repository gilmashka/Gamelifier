package com.gilmashka.gamelifier.core.firebase.analytics

import android.os.Bundle
import com.google.firebase.analytics.FirebaseAnalytics
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class FirebaseAnalyticsTracker @Inject constructor(
    private val firebaseAnalytics: FirebaseAnalytics
) : AnalyticsTracker {

    override fun analyseScreenOpening(screenName: String) {
        val bundle = Bundle().apply {
            putString(FirebaseAnalytics.Param.SCREEN_NAME, screenName)
        }
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, bundle)
    }

    override fun analyseEvent(
        eventName: String,
        eventParameters: Map<String, String>
    ) {
        val bundle = Bundle().apply {
            eventParameters.forEach { (parameter, value) ->
                putString(parameter, value)
            }
        }
        firebaseAnalytics.logEvent(eventName, bundle)
    }
}
