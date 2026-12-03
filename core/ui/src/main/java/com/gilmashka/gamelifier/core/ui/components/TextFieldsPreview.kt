package com.gilmashka.gamelifier.core.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.gilmashka.gamelifier.core.ui.theme.GamelifierTheme

@Preview(name = "TextFields - Light", showBackground = true)
@Composable
private fun TextFieldsLightPreview() {
    GamelifierTheme(darkTheme = false) {
        TextFieldsShowcase()
    }
}

@Preview(name = "TextFields - Dark", showBackground = true)
@Composable
private fun TextFieldsDarkPreview() {
    GamelifierTheme(darkTheme = true) {
        TextFieldsShowcase()
    }
}

@Composable
private fun TextFieldsShowcase() {
    Surface(color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            GamelifierSearchField(
                query = "Elden Ring",
                onQueryChange = {},
            )
            GamelifierTextField(
                value = "gilmashka",
                onValueChange = {},
                label = "Username",
            )
            GamelifierTextField(
                value = "supersecret123",
                onValueChange = {},
                label = "Password",
                isPassword = true,
            )
            GamelifierMultilineTextField(
                value = "Great combat system and atmosphere, played for 60 hours straight.",
                onValueChange = {},
                label = "Review",
                placeholder = "Share your thoughts about the game...",
            )
        }
    }
}