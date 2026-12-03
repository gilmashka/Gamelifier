package com.gilmashka.gamelifier

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.screen.CatalogRoute
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CatalogRoute(
                onNavigateToDetails = { gameId ->
                    // Временная заглушка для проверки клика в Logcat
                    println("Clicked game id: $gameId")
                },
            )
        }
    }
}
