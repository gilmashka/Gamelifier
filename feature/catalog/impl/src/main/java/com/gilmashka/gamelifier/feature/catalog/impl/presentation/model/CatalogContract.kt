package com.gilmashka.gamelifier.feature.catalog.impl.presentation.model

import com.gilmashka.gamelifier.feature.catalog.api.domain.model.Genre
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.OrderingDirection
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.OrderingType
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.Platform

data class CatalogState(
    val isRefreshing: Boolean = false,

    val genreState: GenreStateCurrent = GenreStateCurrent.Loading,
    val platformState: PlatformsStateCurrent = PlatformsStateCurrent.Loading,
    val currentGenre: Genre? = null,
    val currentPlatform: Platform? = null,

    val query: String = "",

    val orderingType: OrderingType = OrderingType.POPULARITY,
    val orderingDirection: OrderingDirection = OrderingDirection.DESC,
)

sealed interface PlatformsStateCurrent{
    data class Content(val platforms: List<Platform> = emptyList()): PlatformsStateCurrent
    data class Error(val message: String?): PlatformsStateCurrent
    data object Loading: PlatformsStateCurrent
}

sealed interface GenreStateCurrent {
    data class Content(val genres: List<Genre> = emptyList()): GenreStateCurrent
    data class Error(val message: String): GenreStateCurrent
    data object Loading: GenreStateCurrent
}

sealed interface CatalogIntent {
    data class GameClicked(val gameId: Int) : CatalogIntent
    data class GenreClicked(val genre: Genre?) : CatalogIntent
    data class PlatformClicked(val platform: Platform?) : CatalogIntent
    data class SearchInput(val query: String) : CatalogIntent

    data class OrderingTypeClicked(val type: OrderingType): CatalogIntent
    data object OrderingDirectionToggle: CatalogIntent

    data object RefreshGenres: CatalogIntent
    data object RefreshPlatforms: CatalogIntent
}

sealed interface CatalogEffect {
    data class NavigateToDetails(val gameId: Int) : CatalogEffect
    data class ShowMessage(val message: String): CatalogEffect

}