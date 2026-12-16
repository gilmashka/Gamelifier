package com.gilmashka.gamelifier.core.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.gilmashka.gamelifier.core.ui.theme.GamelifierTheme

@Preview(name = "LoadingIndicator - Light", showBackground = true)
@Composable
private fun LoadingIndicatorLightPreview() {
    GamelifierTheme(darkTheme = false) {
        LoadingIndicatorPreviewContent()
    }
}

@Preview(name = "LoadingIndicator - Dark", showBackground = true)
@Composable
private fun LoadingIndicatorDarkPreview() {
    GamelifierTheme(darkTheme = true) {
        LoadingIndicatorPreviewContent()
    }
}

@Composable
private fun LoadingIndicatorPreviewContent() {
    Surface {
        Row(
            modifier = Modifier.padding(24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            GamelifierLoadingIndicator()
            GamelifierLoadingIndicator(
                size = 24.dp,
                strokeWidth = 2.dp,
            )
        }
    }
}
