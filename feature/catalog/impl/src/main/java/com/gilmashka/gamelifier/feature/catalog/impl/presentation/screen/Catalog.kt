package com.gilmashka.gamelifier.feature.catalog.impl.presentation.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import com.gilmashka.gamelifier.core.ui.components.GamelifierFilterDropdownChip
import com.gilmashka.gamelifier.core.ui.components.GamelifierSearchField
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.GamePreview
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.Genre
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.Platform
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.model.CatalogEffect
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.model.CatalogIntent
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.model.CatalogState
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.viewmodel.CatalogViewModel
import java.nio.file.WatchEvent

@Composable
fun CatalogRoute(
    onNavigateToDetails: (Int) -> Unit,
    viewModel: CatalogViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    val games = viewModel.feedFlow.collectAsLazyPagingItems()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is CatalogEffect.NavigateToDetails -> onNavigateToDetails(effect.gameId)
                is CatalogEffect.ShowMessage -> {}
            }
        }
    }

    CatalogScreen(
        state = state,
        games = games,
        onIntent = viewModel::onIntent,
    )
}

@Composable
internal fun CatalogScreen(
    state: CatalogState,
    games: LazyPagingItems<GamePreview>,
    onIntent: (CatalogIntent) -> Unit,
) {
    Scaffold(
        topBar = {
            TopScaffoldBar(
                state = state,
                onIntent = onIntent
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            when (val refreshState = games.loadState.refresh) {
                is LoadState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                    )
                }

                is LoadState.Error -> {
                    Column(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(text = refreshState.error.localizedMessage ?: "Ошибка загрузки")
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(onClick = { games.retry() }) {
                            Text(text = "Повторить")
                        }
                    }
                }

                is LoadState.NotLoading -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        items(
                            count = games.itemCount,
                            key = games.itemKey { it.id },
                        ) { index ->
                            val game = games[index]
                            if (game != null) {
                                GameCard(
                                    game = game,
                                    onClick = {
                                        onIntent(CatalogIntent.GameClicked(game.id))
                                    },
                                )
                            }
                        }

                        when (games.loadState.append) {
                            is LoadState.Loading -> {
                                item {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        CircularProgressIndicator()
                                    }
                                }
                            }

                            is LoadState.Error -> {
                                item {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                    ) {
                                        Text(text = "Не удалось загрузить ещё")
                                        Button(onClick = { games.retry() }) {
                                            Text(text = "Повторить")
                                        }
                                    }
                                }
                            }

                            is LoadState.NotLoading -> Unit
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GameCard(
    game: GamePreview,
    onClick: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = game.name,
                style = MaterialTheme.typography.titleMedium,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Рейтинг: ${game.rating}",
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}

@Composable
fun TopScaffoldBar(
    state: CatalogState,
    onIntent: (CatalogIntent) -> Unit
){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.Start
    ) {
        GamelifierSearchField(
            query = state.query,
            onQueryChange = { query ->
                onIntent(CatalogIntent.SearchInput(query))
            }
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            GamelifierFilterDropdownChip(
                items = state.genres,
                selectedItem = state.currentGenre,
                defaultLabel = "Genre",
                itemLabel = {it.name},
                onItemSelected = { genre ->
                    onIntent(CatalogIntent.GenreClicked(genre))
                }
            )

            GamelifierFilterDropdownChip(
                items = state.platforms,
                selectedItem = state.currentPlatform,
                defaultLabel = "Platform",
                itemLabel = {it.name},
                onItemSelected = { platform ->
                    onIntent(CatalogIntent.PlatformClicked(platform))
                }
            )
        }
    }


}