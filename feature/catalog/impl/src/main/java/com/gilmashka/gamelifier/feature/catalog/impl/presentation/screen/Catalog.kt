package com.gilmashka.gamelifier.feature.catalog.impl.presentation.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import com.gilmashka.gamelifier.core.ui.components.ErrorCard
import com.gilmashka.gamelifier.core.ui.components.GamelifierFilterDropdownChip
import com.gilmashka.gamelifier.core.ui.components.GamelifierGameCard
import com.gilmashka.gamelifier.core.ui.components.GamelifierPrimaryIconButton
import com.gilmashka.gamelifier.core.ui.components.GamelifierSearchField
import com.gilmashka.gamelifier.core.ui.components.GamelifierSortSelector
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.GamePreview
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.OrderingDirection
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.OrderingType
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.model.CatalogEffect
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.model.CatalogIntent
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.model.CatalogState
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.model.GenreStateCurrent
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.model.PlatformsStateCurrent
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.viewmodel.CatalogViewModel

@Composable
fun CatalogRoute(
    onNavigateToDetails: (Int) -> Unit,
    viewModel: CatalogViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val games = viewModel.feedFlow.collectAsLazyPagingItems()

    val snackbarHostState = remember { SnackbarHostState() }
    val lifecycleOwner = LocalLifecycleOwner.current
    val currentOnNavigateToDetails by rememberUpdatedState(onNavigateToDetails)

    LaunchedEffect(viewModel.effect, lifecycleOwner) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.effect.collect { effect ->
                when (effect) {
                    is CatalogEffect.NavigateToDetails -> {
                        currentOnNavigateToDetails(effect.gameId)
                    }
                    is CatalogEffect.ShowMessage -> {
                        snackbarHostState.showSnackbar(
                            message = effect.message,
                            duration = SnackbarDuration.Short
                        )
                    }
                }
            }
        }
    }

    LaunchedEffect(games.loadState.refresh) {
        val errorState = games.loadState.refresh as? LoadState.Error
        errorState?.error?.localizedMessage?.let { errorMessage ->
            snackbarHostState.showSnackbar(errorMessage)
        }
    }

    CatalogScreen(
        state = state,
        games = games,
        snackbarHostState = snackbarHostState,
        onIntent = { intent ->
            viewModel.onIntent(intent)
        },
    )
}

@Composable
internal fun CatalogScreen(
    state: CatalogState,
    games: LazyPagingItems<GamePreview>,
    snackbarHostState: SnackbarHostState,
    onIntent: (CatalogIntent) -> Unit,
) {
    val isRefreshing = games.loadState.refresh is LoadState.Loading && games.itemCount > 0

    Scaffold(
        topBar = {
            TopScaffoldBar(
                state = state,
                onIntent = onIntent
            )
        },
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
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
                    ErrorCard(
                        title = "Failed to load catalog",
                        message = refreshState.error.localizedMessage ?: "Unable to load games.",
                        onRetryClick = { games.retry() },
                    )
                }

                is LoadState.NotLoading -> {
                    PullToRefreshBox(
                        isRefreshing = isRefreshing,
                        onRefresh = {
                            games.refresh()
                        },
                        modifier = Modifier.fillMaxSize()
                    ) {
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
                                    GamelifierGameCard(
                                        id = game.id,
                                        name = game.name,
                                        backgroundImage = game.backgroundImage,
                                        rating = game.rating,
                                        metacritic = game.metacritic,
                                        released = game.released,
                                        onClick = { id ->
                                            onIntent(CatalogIntent.GameClicked(id))
                                        }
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
}

@Composable
fun TopScaffoldBar(
    state: CatalogState,
    onIntent: (CatalogIntent) -> Unit
){
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shadowElevation = 4.dp,
    ){
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            GamelifierSearchField(
                query = state.query,
                onQueryChange = { query ->
                    onIntent(CatalogIntent.SearchInput(query))
                }
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                GamelifierSortSelector(
                    items = OrderingType.entries,
                    selectedItem = state.orderingType,
                    isAscending = state.orderingDirection == OrderingDirection.ASC,
                    onItemSelected = { type ->
                        onIntent(CatalogIntent.OrderingTypeClicked(type))
                    },
                    itemLabel = { type ->
                        type.uiTitle
                    },
                    onDirectionToggle = {
                        onIntent(CatalogIntent.OrderingDirectionToggle)
                    }
                )

                when (val genreState = state.genreState) {
                    is GenreStateCurrent.Loading -> {
                        Box(
                            modifier = Modifier
                                .widthIn(min = 124.dp)
                                .height(FilterChipDefaults.Height),
                            contentAlignment = Alignment.Center,
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                strokeWidth = 2.dp,
                            )
                        }
                    }
                    is GenreStateCurrent.Error -> {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier
                                .widthIn(min = 124.dp)
                                .height(FilterChipDefaults.Height)
                                .clip(MaterialTheme.shapes.medium)
                                .clickable { onIntent(CatalogIntent.RefreshGenres) }
                                .border(
                                    width = 2.dp,
                                    color = MaterialTheme.colorScheme.primary,
                                    shape = MaterialTheme.shapes.medium,
                                )
                                .padding(end = 6.dp),
                        ) {
                            GamelifierPrimaryIconButton(
                                icon = Icons.Default.Refresh,
                                onClick = { onIntent(CatalogIntent.RefreshGenres) },
                                modifier = Modifier.size(FilterChipDefaults.Height),
                                contentDescription = "Retry genres",
                            )
                            Text(
                                text = "Retry genres",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.error,
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                    }
                    is GenreStateCurrent.Content -> {
                        GamelifierFilterDropdownChip(
                            items = genreState.genres,
                            selectedItem = state.currentGenre,
                            defaultLabel = "Genre",
                            itemLabel = { it.name },
                            onItemSelected = { genre ->
                                onIntent(CatalogIntent.GenreClicked(genre))
                            },
                        )
                    }
                }

                when (val platformState = state.platformState) {
                    is PlatformsStateCurrent.Loading -> {
                        Box(
                            modifier = Modifier
                                .widthIn(min = 136.dp)
                                .height(FilterChipDefaults.Height),
                            contentAlignment = Alignment.Center,
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                strokeWidth = 2.dp,
                            )
                        }
                    }
                    is PlatformsStateCurrent.Error -> {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier
                                .widthIn(min = 136.dp)
                                .height(FilterChipDefaults.Height)
                                .clip(MaterialTheme.shapes.medium)
                                .clickable { onIntent(CatalogIntent.RefreshPlatforms) }
                                .border(
                                    width = 2.dp,
                                    color = MaterialTheme.colorScheme.primary,
                                    shape = MaterialTheme.shapes.medium,
                                )
                                .padding(end = 6.dp),
                        ) {
                            GamelifierPrimaryIconButton(
                                icon = Icons.Default.Refresh,
                                onClick = { onIntent(CatalogIntent.RefreshPlatforms) },
                                modifier = Modifier.size(FilterChipDefaults.Height),
                                contentDescription = "Retry platforms",
                            )
                            Text(
                                text = "Retry platforms",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.error,
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                    }
                    is PlatformsStateCurrent.Content -> {
                        GamelifierFilterDropdownChip(
                            items = platformState.platforms,
                            selectedItem = state.currentPlatform,
                            defaultLabel = "Platform",
                            itemLabel = { it.name },
                            onItemSelected = { platform ->
                                onIntent(CatalogIntent.PlatformClicked(platform))
                            },
                        )
                    }
                }
            }
        }
    }
}