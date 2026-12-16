package com.playertracker.presentation.players.createPlayer

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.playertracker.data.PlayerDao
import com.playertracker.data.models.Player
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

val RESTRICTED_SYMBOLS = listOf<Char>('\'', '\"', '%', '[', ']', '{', '}', '$', '*')

class CreateEditPlayerViewModel(private val player: Player, private val playerDao: PlayerDao) : ViewModel() {
    private val _uiState = MutableStateFlow(CreateEditPlayerUiState())
    val uiState = _uiState.asStateFlow()

    init {
        _uiState.update { state ->
            state.copy(
                name = player.name
            )
        }
        if (player.id != 0) {
            _uiState.update { state ->
                state.copy(creation = false)
            }
        }
    }

    fun editName(newName: String) {
        if (!newName.any {it in RESTRICTED_SYMBOLS}) {
            _uiState.update { state ->
                state.copy(name = newName)
            }
        }
    }

    fun savePlayer() {
        if (_uiState.value.name == "") {
            _uiState.update { state ->
                state.copy(emptyNameError = true)
            }
        }
        if (!_uiState.value.emptyNameError) {
            viewModelScope.launch {
                val newPlayer = player.copy(name = _uiState.value.name)
                playerDao.insertPlayer(newPlayer)
            }
        }
    }
}