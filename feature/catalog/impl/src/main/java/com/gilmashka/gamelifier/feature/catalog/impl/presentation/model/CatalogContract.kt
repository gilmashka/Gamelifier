package com.gilmashka.gamelifier.feature.catalog.impl.presentation.model

data class CatalogState(
    val isRefreshing: Boolean = false,
)

sealed interface CatalogIntent {
    data class GameClicked(val gameId: Int) : CatalogIntent
}

sealed interface CatalogEffect {
    data class NavigateToDetails(val gameId: Int) : CatalogEffect
}