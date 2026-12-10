package com.gilmashka.gamelifier

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Surface
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.gilmashka.gamelifier.core.ui.theme.GamelifierTheme
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.screen.CatalogRoute
import com.gilmashka.gamelifier.feature.game.impl.presentation.screen.GameRoute
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GamelifierTheme {
                Surface {
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "catalog",
                    ) {
                        composable("catalog") {
                            CatalogRoute(
                                onNavigateToDetails = { gameId ->
                                    navController.navigate("game/$gameId")
                                },
                            )
                        }

                        composable(
                            route = "game/{gameId}",
                            arguments = listOf(
                                navArgument("gameId") { type = NavType.IntType }
                            ),
                        ) {
                            GameRoute(
                                onBackToCatalog = {
                                    navController.popBackStack()
                                },
                            )
                        }
                    }
                }
            }
        }
    }
}