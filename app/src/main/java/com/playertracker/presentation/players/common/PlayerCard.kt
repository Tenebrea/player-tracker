package com.playertracker.presentation.players.common

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.playertracker.data.models.Player
import com.playertracker.ui.theme.PlayerTrackerTheme

@Composable
fun PlayerCard(
    modifier: Modifier = Modifier,
    player: Player,
    onDelete: () -> Unit
) {
    Card(
        modifier = modifier
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = player.name,
                style = MaterialTheme.typography.displaySmall
            )
            Spacer(modifier = Modifier.weight(1f))
            IconButton(
                onClick = onDelete
            ) {
                Icon(
                    imageVector = Icons.Filled.Delete,
                    contentDescription = stringResource(com.playertracker.R.string.delete_player),
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
fun PlayerCardPreview() {
    PlayerTrackerTheme {
        PlayerCard(
            modifier = Modifier.fillMaxWidth(),
            player = Player(name = "New Player"),
            onDelete = {  }
        )
    }
}