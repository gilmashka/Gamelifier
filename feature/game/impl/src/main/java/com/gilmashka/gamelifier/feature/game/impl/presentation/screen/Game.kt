package com.gilmashka.gamelifier.feature.game.impl.presentation.screen

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import com.gilmashka.gamelifier.core.ui.components.ErrorCard
import com.gilmashka.gamelifier.feature.game.impl.presentation.model.GameEffect
import com.gilmashka.gamelifier.feature.game.impl.presentation.model.GameIntent
import com.gilmashka.gamelifier.feature.game.impl.presentation.model.GameStateCurrent
import com.gilmashka.gamelifier.feature.game.impl.presentation.viewmodel.GameViewModel

@Composable
fun GameRoute(
    onBackToCatalog: () -> Unit,
    viewModel: GameViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    val lifecycleOwner = LocalLifecycleOwner.current
    val currentOnBackToCatalog by rememberUpdatedState(onBackToCatalog)

    LaunchedEffect(viewModel.effect, lifecycleOwner) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.effect.collect { effect ->
                when (effect) {
                    GameEffect.BackToCatalog -> {
                        currentOnBackToCatalog()
                    }
                    is GameEffect.ShowMessage -> {
                        snackbarHostState.showSnackbar(
                            message = effect.message,
                            duration = SnackbarDuration.Short
                        )
                    }
                }
            }
        }
    }

    GameScreen(
        currentState = state.current,
        snackbarHostState = snackbarHostState,
        onIntent = viewModel::onIntent
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun GameScreen(
    currentState: GameStateCurrent,
    snackbarHostState: SnackbarHostState,
    onIntent: (GameIntent) -> Unit,
) {
    val showBackFab = currentState is GameStateCurrent.Content ||
            currentState is GameStateCurrent.Loading

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        },
        floatingActionButton = {
            if (showBackFab) {
                FloatingActionButton(
                    onClick = { onIntent(GameIntent.BackToCatalog) },
                    shape = MaterialTheme.shapes.large,
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                    contentColor = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.border(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.outlineVariant,
                        shape = MaterialTheme.shapes.large,
                    ),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Back to catalog",
                    )
                }
            }
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentState) {
                is GameStateCurrent.Content -> {
                    PullToRefreshBox(
                        isRefreshing = false,
                        onRefresh = {
                            onIntent(GameIntent.RefreshPage)
                        },
                        modifier = Modifier.fillMaxSize(),
                    ) {
                        GameCard(
                            game = currentState.game
                        )
                    }
                }
                is GameStateCurrent.Error -> {
                    ErrorCard(
                        message = currentState.message,
                        onRetryClick = {
                            onIntent(GameIntent.RefreshPage)
                        },
                        onBackClick = {
                            onIntent(GameIntent.BackToCatalog)
                        }
                    )
                }
                GameStateCurrent.Loading -> {
                    GameLoadingContent()
                }
            }
        }
    }
}