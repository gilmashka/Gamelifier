package com.gilmashka.gamelifier.core.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun GamelifierTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    CompositionLocalProvider(
        LocalExtendedColors provides extendedColors,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = GamelifierTypography,
            shapes = GamelifierShapes,
            content = content,
        )
    }
}

object GamelifierTheme {
    val extendedColors: ExtendedColors
        @Composable
        @ReadOnlyComposable
        get() = LocalExtendedColors.current
}

@Preview(name = "Light Theme Sample", showBackground = true)
@Composable
private fun GamelifierLightThemePreview() {
    GamelifierTheme(darkTheme = false) {
        ThemeSampleCard(title = "Light: Stone & Copper")
    }
}

@Preview(name = "Dark Theme Sample", showBackground = true)
@Composable
private fun GamelifierDarkThemePreview() {
    GamelifierTheme(darkTheme = true) {
        ThemeSampleCard(title = "Dark: Metal & Cobalt")
    }
}

@Composable
private fun ThemeSampleCard(title: String) {
    Surface(color = MaterialTheme.colorScheme.background) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainer,
            ),
            shape = MaterialTheme.shapes.medium,
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "Cyberpunk 2077",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Surface(
                        color = GamelifierTheme.extendedColors.ratingHigh,
                        shape = MaterialTheme.shapes.small,
                    ) {
                        Text(
                            text = "86",
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelLarge,
                            color = GamelifierTheme.extendedColors.onRatingHigh,
                        )
                    }
                }
                Text(
                    text = "Action RPG • PC, PS5, Xbox Series X/S",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Button(
                    onClick = {},
                    shape = MaterialTheme.shapes.medium,
                ) {
                    Text(
                        text = "Add to Library",
                        style = MaterialTheme.typography.labelLarge,
                    )
                }
            }
        }
    }
}