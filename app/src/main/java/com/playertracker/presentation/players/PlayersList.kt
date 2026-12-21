package com.playertracker.presentation.players

import android.view.RoundedCorner
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.playertracker.R
import com.playertracker.data.models.Player
import com.playertracker.presentation.players.common.PlayerCard
import com.playertracker.ui.theme.PlayerTrackerTheme

@Composable
fun PlayersList(
    modifier: Modifier = Modifier,
    uiState: PlayerListUiState,
    onDeletePlayer: (Player) -> Unit,
    onAddPlayer: () -> Unit,
    onDialogAnswer: (Boolean) -> Unit,
    onPlayerClick: (Player) -> Unit
) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddPlayer,
                modifier = Modifier
                    .size(16.dp)
                    .clip(RoundedCornerShape(999.dp))
                    .background(MaterialTheme.colorScheme.primary)
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = stringResource(R.string.add_new_player),
                    tint = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = modifier.padding(paddingValues),
            contentPadding = PaddingValues(8.dp)
        ) {
            items(uiState.players, key = { player -> player.id }) { player ->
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
            playerName = uiState.playerToDelete.name,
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
                    Player(id = 1, name = "Player One"),
                    Player(id = 2, name = "Player Two"),
                    Player(id = 3, name = "Player Three")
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
                    Player(id = 1, name = "Player One"),
                    Player(id = 2, name = "Player Two"),
                    Player(id = 3, name = "Player Three")
                ),
                playerToDelete = Player(id = 1, name = "Player One")
            ),
            onDeletePlayer = { },
            onAddPlayer = { },
            onDialogAnswer = { },
            onPlayerClick = { }
        )
    }
}

