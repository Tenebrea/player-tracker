package com.playertracker.presentation.players

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.playertracker.data.PlayerDao
import com.playertracker.data.models.Player
import com.playertracker.data.models.PlayerWithNotes
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.koin.core.annotation.InjectedParam
import org.koin.core.annotation.KoinViewModel


@KoinViewModel
class PlayerViewModel(
    private val playerDao: PlayerDao
) : ViewModel() {
    private val _uiState = MutableStateFlow(PlayerListUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            playerDao.getPlayers()
                .distinctUntilChanged()
                .collect { players -> _uiState.update { state -> state.copy(players = players) }
            }
        }
    }

    fun promptToDeletePlayer(player: PlayerWithNotes) {
        _uiState.update { state ->
            state.copy(playerToDelete = player)
        }
    }

    fun deletePlayerDialogAnswer(delete: Boolean) {
        if (delete) {
            _uiState.value.playerToDelete?.let {
                viewModelScope.launch {
                    playerDao.deletePlayer(it.player)
                }
            }
        }
        _uiState.update { state ->
            state.copy(playerToDelete = null)
        }
    }

    fun addPlayer(): Int {
        return runBlocking { playerDao.insertPlayer(Player(name = "")).toInt() }
    }
}