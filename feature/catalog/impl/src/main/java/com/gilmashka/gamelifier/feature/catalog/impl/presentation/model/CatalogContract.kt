package com.gilmashka.gamelifier.feature.catalog.impl.presentation.model

import com.gilmashka.gamelifier.feature.catalog.api.domain.model.Genre
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.Platform

data class CatalogState(
    val isRefreshing: Boolean = false,

    val genres: List<Genre> = emptyList(),
    val platforms: List<Platform> = emptyList(),
    val currentGenre: Genre? = null,
    val currentPlatform: Platform? = null,

    val query: String = ""
)

sealed interface CatalogIntent {
    data class GameClicked(val gameId: Int) : CatalogIntent
    data class GenreClicked(val genre: Genre?) : CatalogIntent
    data class PlatformClicked(val platform: Platform?) : CatalogIntent
    data class SearchInput(val query: String) : CatalogIntent
}

sealed interface CatalogEffect {
    data class NavigateToDetails(val gameId: Int) : CatalogEffect
    data class ShowMessage(val message: String): CatalogEffect

}