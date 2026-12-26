package com.playertracker.navigation

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.playertracker.presentation.players.PlayerViewModel
import com.playertracker.presentation.players.PlayersList
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.navigation.toRoute
import com.playertracker.presentation.players.createPlayer.CreateEditPlayerScreen
import com.playertracker.presentation.players.createPlayer.CreateEditPlayerViewModel

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = PlayerList,
        modifier = modifier
    ) {
        composable<PlayerList> {
            val playerListViewModel = koinViewModel<PlayerViewModel>{ parametersOf() }
            val uiState = playerListViewModel.uiState.collectAsState().value
            PlayersList(
                modifier = Modifier.fillMaxWidth(),
                uiState = uiState,
                onDeletePlayer = { playerListViewModel.promptToDeletePlayer(it) },
                onAddPlayer = { navController.navigate(PlayerRoute(playerListViewModel.addPlayer(), true)) },
                onDialogAnswer = { playerListViewModel.deletePlayerDialogAnswer(it) },
                onPlayerClick = { navController.navigate(PlayerRoute(it.player.id, false)) }
            )
        }

        composable<PlayerRoute> { backstackEntry ->
            val playerRoute: PlayerRoute = backstackEntry.toRoute()
            val viewModel = koinViewModel<CreateEditPlayerViewModel> { parametersOf(playerRoute.playerId, playerRoute.create) }
            val uiState = viewModel.uiState.collectAsState()

            BackHandler(true) {
                if (uiState.value.creation) { viewModel.deletePlayer() }
                navController.navigateUp()
            }

            if (uiState.value.creation) {
                val lifecycleOwner = LocalLifecycleOwner.current
                DisposableEffect(lifecycleOwner) {
                    val observer = LifecycleEventObserver { _, event ->
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            viewModel.deletePlayer()
                        }
                    }
                    lifecycleOwner.lifecycle.addObserver(observer)

                    onDispose {
                        lifecycleOwner.lifecycle.removeObserver(observer)
                    }
                }
            }

            CreateEditPlayerScreen(
                modifier = Modifier.fillMaxWidth(),
                uiState = uiState.value,
                onNameChange = { viewModel.editName(it) },
                onBack = {
                    if (uiState.value.creation) { viewModel.deletePlayer() }
                    navController.navigateUp()
                         },
                onSave = {
                    val saveResult = viewModel.savePlayer()
                    if (saveResult) {
                        navController.navigateUp()
                    }
                },
                onMenuToggle = { viewModel.toggleDropdownMenu(it) },
                onAddNote = {
                    viewModel.addNote()
                    viewModel.toggleDropdownMenu(false)
                            },
                onNoteClick = { viewModel.openNoteDialog(it) },
                onDismissNoteDialog = { viewModel.onDismissDialog() },
                onNoteNameChange = { viewModel.onNoteNameChange(it) },
                onNoteSave = {
                    viewModel.onNoteSave()
                    viewModel.onDismissDialog()
                }
            )
        }
    }
}