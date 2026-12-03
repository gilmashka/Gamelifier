package com.gilmashka.gamelifier.core.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.gilmashka.gamelifier.core.ui.theme.GamelifierTheme

@Preview(name = "Buttons - Light", showBackground = true)
@Composable
private fun ButtonsLightPreview() {
    GamelifierTheme(darkTheme = false) {
        ButtonsShowcase()
    }
}

@Preview(name = "Buttons - Dark", showBackground = true)
@Composable
private fun ButtonsDarkPreview() {
    GamelifierTheme(darkTheme = true) {
        ButtonsShowcase()
    }
}

@Composable
private fun ButtonsShowcase() {
    Surface(color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = "Primary Buttons",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                GamelifierPrimaryButton(
                    text = "Add to Library",
                    onClick = {},
                    leadingIcon = Icons.Default.Add,
                )
                GamelifierPrimaryButton(
                    text = "Disabled",
                    onClick = {},
                    enabled = false,
                )
            }

            Text(
                text = "Secondary Buttons",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                GamelifierSecondaryButton(
                    text = "Share Game",
                    onClick = {},
                    leadingIcon = Icons.Default.Share,
                )
                GamelifierSecondaryButton(
                    text = "Disabled",
                    onClick = {},
                    enabled = false,
                )
            }

            Text(
                text = "Icon Buttons",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                GamelifierPrimaryIconButton(
                    icon = Icons.Default.Search,
                    contentDescription = "Search",
                    onClick = {},
                )
                GamelifierPrimaryIconButton(
                    icon = Icons.Default.Search,
                    contentDescription = "Search Disabled",
                    onClick = {},
                    enabled = false,
                )
                GamelifierSecondaryIconButton(
                    icon = Icons.Default.FavoriteBorder,
                    contentDescription = "Favorite",
                    onClick = {},
                )
                GamelifierSecondaryIconButton(
                    icon = Icons.Default.FavoriteBorder,
                    contentDescription = "Favorite Disabled",
                    onClick = {},
                    enabled = false,
                )
            }
        }
    }
}