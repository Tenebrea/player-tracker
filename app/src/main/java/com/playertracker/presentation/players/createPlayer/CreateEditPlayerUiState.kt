package com.playertracker.presentation.players.createPlayer

data class CreateEditPlayerUiState(
    val name: String = "",
    val emptyNameError: Boolean = false,
    val creation: Boolean = true,
    val isLoading: Boolean = true
)
