package com.playertracker

import com.playertracker.data.PlayerDao
import com.playertracker.data.models.Player
import com.playertracker.mocks.MockPlayerDao
import com.playertracker.presentation.players.PlayerViewModel
import com.playertracker.util.playerList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Test

import org.junit.Assert.*
import org.junit.Before

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class PlayersListViewModelTest {
    private lateinit var dao: PlayerDao
    private lateinit var viewModel: PlayerViewModel
    val testDispatcher = StandardTestDispatcher()

    @OptIn(ExperimentalCoroutinesApi::class)
    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        dao = MockPlayerDao(playerList)
        viewModel = PlayerViewModel(dao)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @After
    fun cleanUp() {
        Dispatchers.resetMain()
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun playerViewModel_deletePlayerDialogAnswer_true() = runTest {
        advanceUntilIdle()

        val playerToDelete = Player(id = 1, name = "Aria")
        val finalListOfPlayers = listOf(
            Player(id = 2, name = "Bram"),
            Player(id = 3, name = "Corin"),
        )

        viewModel.promptToDeletePlayer(playerToDelete)
        var uiState = viewModel.uiState.value
        assertEquals(playerList, uiState.players)
        assertEquals(playerToDelete, uiState.playerToDelete)
        viewModel.deletePlayerDialogAnswer(true)

        advanceUntilIdle()

        uiState = viewModel.uiState.value
        assertEquals(null, uiState.playerToDelete)
        assertEquals(finalListOfPlayers, uiState.players)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun playerViewModel_deletePlayerDialogAnswer_false() = runTest {
        advanceUntilIdle()

        val playerToDelete = Player(id = 1, name = "Aria")


        viewModel.promptToDeletePlayer(playerToDelete)
        var uiState = viewModel.uiState.value
        assertEquals(playerList, uiState.players)
        assertEquals(playerToDelete, uiState.playerToDelete)
        viewModel.deletePlayerDialogAnswer(false)

        advanceUntilIdle()

        uiState = viewModel.uiState.value
        assertEquals(null, uiState.playerToDelete)
        assertEquals(playerList, uiState.players)
    }
}