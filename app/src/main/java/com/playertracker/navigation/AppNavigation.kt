package com.playertracker.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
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
                onAddPlayer = { navController.navigate(PlayerRoute(0)) },
                onDialogAnswer = { playerListViewModel.deletePlayerDialogAnswer(it) },
                onPlayerClick = { navController.navigate(PlayerRoute(it.player.id)) }
            )
        }

        composable<PlayerRoute> { backstackEntry ->
            val playerRoute: PlayerRoute = backstackEntry.toRoute()
            val viewModel = koinViewModel<CreateEditPlayerViewModel> { parametersOf(playerRoute.playerId) }
            val uiState = viewModel.uiState.collectAsState()

            CreateEditPlayerScreen(
                modifier = Modifier.fillMaxWidth(),
                uiState = uiState.value,
                onNameChange = { viewModel.editName(it) },
                onBack = { navController.navigateUp() },
                onSave = {
                    val saveResult = viewModel.savePlayer()
                    if (saveResult) {
                        navController.navigateUp()
                    }
                }
            )
        }
    }
}