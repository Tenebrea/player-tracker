package com.playertracker.presentation.players.common

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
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
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.playertracker.data.models.Player
import com.playertracker.ui.theme.PlayerTrackerTheme

@Composable
fun PlayerCard(
    modifier: Modifier = Modifier,
    player: Player,
    onDelete: () -> Unit,
    onClick: () -> Unit,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    Card(
        modifier = modifier.clickable(onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(contentPadding),
            contentAlignment = Alignment.TopStart
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .zIndex(1f)
            ) {
                Text(
                    text = player.name,
                    style = MaterialTheme.typography.displaySmall
                )
            }
            IconButton(
                onClick = onDelete,
                modifier = Modifier.align(Alignment.TopEnd)
            ) {
                Icon(
                    imageVector = Icons.Filled.Delete,
                    contentDescription = stringResource(com.playertracker.R.string.delete_player),
                    modifier = Modifier.size(16.dp).zIndex(10f)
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
            onDelete = { },
            onClick = { },
            contentPadding = PaddingValues(12.dp)
        )
    }
}