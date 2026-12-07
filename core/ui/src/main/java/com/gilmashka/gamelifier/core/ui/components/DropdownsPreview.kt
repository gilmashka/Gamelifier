package com.gilmashka.gamelifier.core.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.gilmashka.gamelifier.core.ui.theme.GamelifierTheme

@Preview(name = "Dropdowns - Light", showBackground = true)
@Composable
private fun DropdownLightPreview() {
    GamelifierTheme(darkTheme = false) {
        DropdownShowcase()
    }
}

@Preview(name = "Dropdowns - Dark", showBackground = true)
@Composable
private fun DropdownDarkPreview() {
    GamelifierTheme(darkTheme = true) {
        DropdownShowcase()
    }
}

@Composable
private fun DropdownShowcase() {
    val genres = remember { listOf("Action", "RPG", "Indie", "Strategy", "Shooter") + (6..40).map { "Genre #$it" } }
    val platforms = remember { listOf("PC", "PlayStation 5", "Xbox Series X/S", "Nintendo Switch") }

    var selectedDropdownItem by remember { mutableStateOf<String?>(genres[1]) }
    var selectedGenreChip by remember { mutableStateOf<String?>("RPG") }
    var selectedPlatformChip by remember { mutableStateOf<String?>(null) }

    Surface(color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = "Filter Chips",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                GamelifierFilterDropdownChip(
                    items = genres,
                    selectedItem = selectedGenreChip,
                    defaultLabel = "Genre",
                    onItemSelected = { selectedGenreChip = it },
                )
                GamelifierFilterDropdownChip(
                    items = platforms,
                    selectedItem = selectedPlatformChip,
                    defaultLabel = "Platform",
                    onItemSelected = { selectedPlatformChip = it },
                )
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            Text(
                text = "Form Dropdown (40 items)",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            GamelifierDropdown(
                items = genres,
                selectedItem = selectedDropdownItem,
                onItemSelected = { selectedDropdownItem = it },
                label = "Category",
            )
            GamelifierDropdown(
                items = genres,
                selectedItem = null,
                onItemSelected = {},
                label = "Empty state",
                placeholder = "Choose option...",
            )
        }
    }
}