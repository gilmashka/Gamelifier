package com.gilmashka.gamelifier.core.firebase.analytics

import android.util.Log
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LoggingAnalyticsTracker @Inject constructor(): AnalyticsTracker {
    override fun analyseScreenOpening(screenName: String) {
        Log.i(TAG, screenName)
    }

    override fun analyseEvent(
        eventName: String,
        eventParameters: Map<String, String>
    ) {
        val msg = eventParameters.entries.joinToString(separator = "\n") { (parameter, value) ->
            "Parameter: $parameter, Value: $value"
        }
        Log.d(TAG, msg)
    }

    companion object {
        const val TAG = "AnalyticsTracker"
    }
}