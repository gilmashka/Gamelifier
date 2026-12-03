package com.gilmashka.gamelifier.feature.catalog.impl.presentation.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import com.gilmashka.gamelifier.feature.catalog.api.domain.model.GamePreview
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.model.CatalogEffect
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.model.CatalogIntent
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.model.CatalogState
import com.gilmashka.gamelifier.feature.catalog.impl.presentation.viewmodel.CatalogViewModel

@Composable
fun CatalogRoute(
    onNavigateToDetails: (Int) -> Unit,
    viewModel: CatalogViewModel = hiltViewModel(),
) {
    // 1. Подписываемся на MVI-стейт с учётом жизненного цикла экрана
    val state by viewModel.state.collectAsStateWithLifecycle()

    // 2. Превращаем Flow<PagingData> в объект, который умеет читать LazyColumn
    val games = viewModel.feedFlow.collectAsLazyPagingItems()

    // 3. Слушаем одноразовые команды (Effect) из Channel
    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is CatalogEffect.NavigateToDetails -> onNavigateToDetails(effect.gameId)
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
    Scaffold { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            when (val refreshState = games.loadState.refresh) {
                // Первая загрузка списка
                is LoadState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                    )
                }

                // Ошибка при первой загрузке (например, нет сети)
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

                // Данные успешно загружены — рисуем список
                is LoadState.NotLoading -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        items(
                            count = games.itemCount,
                            key = games.itemKey { it.id }, // Помогает Compose не перерисовывать лишнее
                        ) { index ->
                            val game = games[index]
                            if (game != null) {
                                GameCard(
                                    game = game,
                                    onClick = {
                                        // Шлём Intent наверх, не вызывая навигацию напрямую
                                        onIntent(CatalogIntent.GameClicked(game.id))
                                    },
                                )
                            }
                        }

                        // Подвал списка: догрузка следующей страницы при скролле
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