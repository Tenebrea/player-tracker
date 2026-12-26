package com.playertracker.presentation.players.createPlayer

import android.app.Activity
import android.database.sqlite.SQLiteException
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.playertracker.data.PlayerDao
import com.playertracker.data.models.Note
import com.playertracker.data.models.Player
import com.playertracker.data.models.PlayerWithNotes
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.koin.core.annotation.InjectedParam
import org.koin.core.annotation.KoinViewModel

val RESTRICTED_SYMBOLS = listOf<Char>('\'', '\"', '%', '[', ']', '{', '}', '$', '*')

@KoinViewModel
class CreateEditPlayerViewModel(
    @InjectedParam private val playerId: Int,
    @InjectedParam create: Boolean,
    private val playerDao: PlayerDao
) : ViewModel() {
    private val _uiState = MutableStateFlow(CreateEditPlayerUiState())
    val uiState = _uiState.asStateFlow()
    private var player by mutableStateOf(PlayerWithNotes(Player(0, "")))

    private var playerCollection: Job? = null

    init {
        _uiState.update { state ->
            state.copy(creation = create)
        }
        try {
            playerCollection = viewModelScope.launch {
                playerDao.getPlayerById(playerId)
                    .collect {
                        player=it
                        _uiState.update { state ->
                            state.copy(
                                name = player.player.name,
                                notes = player.notes,
                            )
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
            viewModelScope.launch {
                val changedPlayer = player.player.copy(name = newName)

                playerDao.updatePlayer(changedPlayer)
            }
        }
    }

    fun toggleDropdownMenu(isExpanded: Boolean) {
        _uiState.update { state ->
            state.copy(menuExpanded = isExpanded)
        }
    }

    fun addNote() {
        _uiState.update { state ->
            state.copy(
                noteToEdit = Note(name = "", playerId = player.player.id)
            )
        }
    }

    fun openNoteDialog(note: Note) {
        _uiState.update { state ->
            state.copy(
                noteToEdit = note
            )
        }
    }

    fun onDismissDialog() {
        _uiState.update { state ->
            state.copy(
                noteToEdit = null
            )
        }
    }

    fun onNoteNameChange(newName: String) {
        _uiState.value.noteToEdit?.let { note ->
            val changedNote = note.copy(name = newName)

            _uiState.update { state ->
                state.copy(
                    noteToEdit = changedNote
                )
            }
        }
    }

    fun onNoteSave() {
        _uiState.value.noteToEdit?.let { note ->
            if (note.name == "") {
                _uiState.update { state ->
                    state.copy(
                        emptyNoteNameError = true
                    )
                }
            }
            if (!_uiState.value.emptyNoteNameError) {
                viewModelScope.launch {
                    playerDao.insertNote(note)
                }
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
                playerDao.updatePlayer(newPlayer.player)
                playerDao.insertNotes(player.notes)
            }
            return true
        }
        return false
    }

    fun deletePlayer() {
        playerCollection?.cancel()
        viewModelScope.launch {
            playerDao.deletePlayer(player.player)
        }
    }
}