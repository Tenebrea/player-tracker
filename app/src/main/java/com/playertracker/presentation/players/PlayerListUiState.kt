package com.playertracker.presentation.players

import com.playertracker.data.models.Player
import com.playertracker.data.models.PlayerWithNotes

data class PlayerListUiState(
    val players: List<PlayerWithNotes> = emptyList(),
    val playerToDelete: PlayerWithNotes? = null
)
