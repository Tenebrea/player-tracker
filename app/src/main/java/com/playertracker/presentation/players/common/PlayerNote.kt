package com.playertracker.presentation.players.common

import android.service.autofill.OnClickAction
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.playertracker.ui.theme.PlayerTrackerTheme

@Composable
fun PlayerNote(
    modifier: Modifier = Modifier,
    text: String,
    contentPadding: PaddingValues,
    onClick: () -> Unit
) {
    Card(
        modifier,
        colors = CardDefaults.cardColors()
    ) {
        Box(
            modifier = Modifier
                .clickable(onClick=onClick)
                .padding(contentPadding)
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@PreviewLightDark
@Composable
fun PlayerNotePreview() {
    PlayerTrackerTheme {
        PlayerNote(
            modifier = Modifier,
            text = "Player note",
            contentPadding = PaddingValues(12.dp),
            onClick = {}
        )
    }
}