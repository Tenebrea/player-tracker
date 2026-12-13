package com.playertracker.presentation.players

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.playertracker.data.PlayerDao
import com.playertracker.data.models.Player
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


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

    fun promptToDeletePlayer(player: Player) {
        _uiState.update { state ->
            state.copy(playerToDelete = player)
        }
    }

    fun deletePlayerDialogAnswer(delete: Boolean) {
        if (delete) {
            _uiState.value.playerToDelete?.let {
                viewModelScope.launch {
                    playerDao.deletePlayer(it)
                }
            }
        }
        _uiState.update { state ->
            state.copy(playerToDelete = null)
        }
    }

    fun addPlayer() {
        viewModelScope.launch {
            playerDao.insertPlayer(Player(name = ""))
        }
    }
}