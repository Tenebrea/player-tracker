package com.playertracker

import com.playertracker.data.PlayerDao
import com.playertracker.data.models.Player
import com.playertracker.mocks.MockPlayerDao
import com.playertracker.presentation.players.PlayerViewModel
import com.playertracker.presentation.players.createPlayer.CreateEditPlayerViewModel
import com.playertracker.util.playerList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class CreateEditPlayerViewModelTest {
    private lateinit var dao: PlayerDao
    private lateinit var viewModel: CreateEditPlayerViewModel
    private val testDispatcher = StandardTestDispatcher()

    @OptIn(ExperimentalCoroutinesApi::class)
    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        dao = MockPlayerDao(playerList)
        viewModel = CreateEditPlayerViewModel(0, dao)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @After
    fun cleanUp() {
        Dispatchers.resetMain()
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun createEditPlayerViewModel_init_creationModeActive() = runTest {
        advanceUntilIdle()

        val uiState = viewModel.uiState.value
        assertTrue(uiState.creation)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun createEditPlayerViewModel_editName_noRestrictedSymbols() = runTest {
        advanceUntilIdle()
        val resultString = "Some string without restricted symbols"

        var uiState = viewModel.uiState.value
        assertEquals("", uiState.name)

        viewModel.editName(resultString)
        uiState = viewModel.uiState.value
        assertEquals(resultString, uiState.name)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun createEditPlayerViewModel_editName_withRestrictedSymbols() = runTest {
        advanceUntilIdle()
        val resultString = "Some%%%ed sy%%%mbols"

        var uiState = viewModel.uiState.value
        assertEquals("", uiState.name)

        viewModel.editName(resultString)
        uiState = viewModel.uiState.value
        assertEquals("", uiState.name)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun createEditPlayerViewModel_savePlayer_noErrors() = runTest {
        advanceUntilIdle()
        val name = "some name"
        val resultList = listOf(
            Player(id = 1, name = "Aria"),
            Player(id = 2, name = "Bram"),
            Player(id = 3, name = "Corin"),
            Player(id = 4, name = "some name"),
        )

        var uiState = viewModel.uiState.value
        assertEquals("", uiState.name)

        viewModel.editName(name)
        assertTrue(viewModel.savePlayer())

        advanceUntilIdle()

        val finalPlayers = dao.getPlayers().first()
        assertEquals(resultList, finalPlayers)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun createEditPlayerViewModel_savePlayer_nameErrors() = runTest {
        advanceUntilIdle()
        val name = ""

        var uiState = viewModel.uiState.value
        assertEquals("", uiState.name)

        viewModel.editName(name)
        assertFalse(viewModel.savePlayer())

        advanceUntilIdle()

        uiState = viewModel.uiState.value
        val finalPlayers = dao.getPlayers().first()
        assertEquals(playerList, finalPlayers)
        assertEquals(name, uiState.name)
        assertTrue(uiState.emptyNameError)
    }
}