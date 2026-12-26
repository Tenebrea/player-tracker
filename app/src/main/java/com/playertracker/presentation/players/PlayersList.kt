package com.playertracker.presentation.players

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.playertracker.R
import com.playertracker.data.models.Player
import com.playertracker.data.models.PlayerWithNotes
import com.playertracker.presentation.players.common.PlayerCard
import com.playertracker.ui.theme.PlayerTrackerTheme

@Composable
fun PlayersList(
    modifier: Modifier = Modifier,
    uiState: PlayerListUiState,
    onDeletePlayer: (PlayerWithNotes) -> Unit,
    onAddPlayer: () -> Unit,
    onDialogAnswer: (Boolean) -> Unit,
    onPlayerClick: (PlayerWithNotes) -> Unit
) {
    Scaffold(
        contentWindowInsets = WindowInsets(0),
        modifier = modifier,
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddPlayer,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier
                    .clip(RoundedCornerShape(999.dp))
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = stringResource(R.string.add_new_player)
                )
            }
        },
        floatingActionButtonPosition = FabPosition.End
    ) { paddingValues ->
        LazyColumn(
            contentPadding = paddingValues,
        ) {
            items(uiState.players, key = { player -> player.player.id }) { player ->
                PlayerCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    player = player,
                    onDelete = { onDeletePlayer(player) },
                    onClick = { onPlayerClick(player) },
                    contentPadding = PaddingValues(12.dp)
                )
            }
            if (uiState.players.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = stringResource(R.string.no_players),
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                }
            }
        }
    }
    if (uiState.playerToDelete != null) {
        DeleteUserDialog(
            modifier = Modifier,
            onDismiss = { onDialogAnswer(false) },
            playerName = uiState.playerToDelete.player.name,
            onPlayerDelete = { onDialogAnswer(true) }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeleteUserDialog(
    modifier: Modifier = Modifier,
    onDismiss: () -> Unit,
    playerName: String,
    onPlayerDelete: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        modifier = modifier,
        title = {
            Text(text = stringResource(R.string.delete_user))
        },
        text = {
            Text(text = stringResource(R.string.are_you_sure_you_want_to_delete_player, playerName))
        },
        confirmButton = {
            TextButton(onClick = onPlayerDelete) {
                Text(stringResource(R.string.yes))
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss
            ) { 
                Text(text = stringResource(R.string.cancel))
            }
        }
    )
}

@PreviewLightDark
@Composable
fun PlayersListPreview() {
    PlayerTrackerTheme {
        PlayersList(
            modifier = Modifier.fillMaxSize(),
            uiState = PlayerListUiState(
                players = listOf(
                    PlayerWithNotes(
                        Player(id = 1, name = "Player One"),
                        notes = emptyList()
                    ),
                    PlayerWithNotes(
                        Player(id = 2, name = "Player Two"),
                        notes = emptyList()
                    ),
                    PlayerWithNotes(
                        Player(id = 3, name = "Player Three"),
                        notes = emptyList()
                    )
                )
            ),
            onDeletePlayer = { },
            onAddPlayer = { },
            onDialogAnswer = { },
            onPlayerClick = { }
        )
    }
}

@PreviewLightDark
@Composable
fun PlayersDeleteDialogPreview() {
    PlayerTrackerTheme {
        PlayersList(
            modifier = Modifier.fillMaxSize(),
            uiState = PlayerListUiState(
                players = listOf(
                    PlayerWithNotes(
                        Player(id = 1, name = "Player One"),
                        notes = emptyList()
                    ),
                    PlayerWithNotes(
                        Player(id = 2, name = "Player Two"),
                        notes = emptyList()
                    ),
                    PlayerWithNotes(
                        Player(id = 3, name = "Player Three"),
                        notes = emptyList()
                    )
                ),
                playerToDelete = PlayerWithNotes(
                    Player(id = 1, name = "Player One"),
                    notes = emptyList()
                )
            ),
            onDeletePlayer = { },
            onAddPlayer = { },
            onDialogAnswer = { },
            onPlayerClick = { }
        )
    }
}

