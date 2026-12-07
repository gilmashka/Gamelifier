package com.gilmashka.gamelifier

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.Surface
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.screen.CatalogRoute
import com.gilmashka.gamelifier.ui.theme.GamelifierTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GamelifierTheme{
                Surface {
                    CatalogRoute(
                        onNavigateToDetails = { gameId ->
                            println("Clicked game id: $gameId")
                        },
                    )
                }
            }
        }
    }
}
