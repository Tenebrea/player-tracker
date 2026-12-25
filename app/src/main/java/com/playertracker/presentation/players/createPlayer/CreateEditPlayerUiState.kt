package com.playertracker.presentation.players.createPlayer

import com.playertracker.data.models.Note

data class CreateEditPlayerUiState(
    val name: String = "",
    val emptyNameError: Boolean = false,
    val creation: Boolean = true,
    val isLoading: Boolean = true,
    val notes: List<Note>
)
