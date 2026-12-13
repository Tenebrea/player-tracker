package com.playertracker.presentation.players

import com.playertracker.data.models.Player

data class PlayerListUiState(
    val players: List<Player> = emptyList(),
    val playerToDelete: Player? = null
)
