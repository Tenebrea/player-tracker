package com.playertracker.presentation.players.createPlayer

import android.database.sqlite.SQLiteException
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.playertracker.data.PlayerDao
import com.playertracker.data.models.Player
import com.playertracker.data.models.PlayerWithNotes
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.core.annotation.InjectedParam
import org.koin.core.annotation.KoinViewModel

val RESTRICTED_SYMBOLS = listOf<Char>('\'', '\"', '%', '[', ']', '{', '}', '$', '*')

@KoinViewModel
class CreateEditPlayerViewModel(
    @InjectedParam playerId: Int,
    private val playerDao: PlayerDao
) : ViewModel() {
    private val _uiState = MutableStateFlow(CreateEditPlayerUiState())
    val uiState = _uiState.asStateFlow()
    private var player by mutableStateOf(PlayerWithNotes(Player(0, "")))

    init {
        try {
            viewModelScope.launch {
                playerDao.getPlayerById(playerId)?.let { player=it }
                _uiState.update { state ->
                    state.copy(
                        name = player.player.name
                    )
                }
                if (player.player.id != 0) {
                    _uiState.update { state ->
                        state.copy(creation = false)
                    }
                }
            }
        } catch (e: SQLiteException) {
            // TODO: Process database exceptions
        }
    }

    fun editName(newName: String) {
        if (!newName.any {it in RESTRICTED_SYMBOLS}) {
            _uiState.update { state ->
                state.copy(name = newName)
            }
        }
    }

    fun savePlayer(): Boolean {
        """Returns false if encounters an error"""
        if (_uiState.value.name == "") {
            _uiState.update { state ->
                state.copy(emptyNameError = true)
            }
        }
        if (!_uiState.value.emptyNameError) {
            viewModelScope.launch {
                val newPlayer = player.copy(player = player.player.copy(name = _uiState.value.name))
                playerDao.insertPlayer(newPlayer.player)
                playerDao.insertNotes(player.notes)
            }
            return true
        }
        return false
    }
}