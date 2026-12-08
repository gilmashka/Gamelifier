package com.gilmashka.gamelifier.core.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.gilmashka.gamelifier.core.ui.theme.GamelifierTheme

@Preview(showBackground = true)
@Composable
private fun GamelifierGameCardPreview() {
    GamelifierTheme(
        darkTheme = true
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            GamelifierGameCard(
                name = "Cyberpunk 2077",
                backgroundImage = null,
                rating = 3.00,
                metacritic = 50,
                released = "2020",
                onClick = {},
                id = 1
            )
            GamelifierGameCard(
                name = "Unannounced Industrial Prototype With Very Long Title",
                backgroundImage = null,
                rating = 0.0,
                metacritic = 0,
                onClick = {},
                released = null,
                id = 0
            )
        }
    }
}