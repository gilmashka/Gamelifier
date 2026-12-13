package com.gilmashka.gamelifier.core.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.gilmashka.gamelifier.core.ui.theme.GamelifierTheme


@Preview(name = "ErrorCard - Light", showBackground = true)
@Composable
private fun ErrorCardLightPreview() {
    GamelifierTheme(darkTheme = false) {
        ErrorCard(
            title = "Failed to load game",
            message = "Unable to load game details. Check your connection and try again.",
            onRetryClick = {},
            onBackClick = {},
        )
    }
}

@Preview(name = "ErrorCard - Dark", showBackground = true)
@Composable
private fun ErrorCardDarkPreview() {
    GamelifierTheme(darkTheme = true) {
        ErrorCard(
            title = "Failed to load game",
            message = "Unable to load game details. Check your connection and try again.",
            onRetryClick = {},
        )
    }
}