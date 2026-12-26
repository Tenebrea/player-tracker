package com.playertracker.presentation.players.createPlayer

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.playertracker.R
import com.playertracker.data.models.Note
import com.playertracker.presentation.players.common.PlayerNote
import com.playertracker.ui.theme.PlayerTrackerTheme
import org.w3c.dom.Text

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateEditPlayerScreen(
    modifier: Modifier = Modifier,
    uiState: CreateEditPlayerUiState,
    onNameChange: (String) -> Unit,
    onBack: () -> Unit,
    onSave: () -> Unit,
    onMenuToggle: (Boolean) -> Unit,
    onAddNote: () -> Unit,
    onDismissNoteDialog: () -> Unit,
    onNoteClick: (Note) -> Unit,
    onNoteNameChange: (String) -> Unit,
    onNoteSave: () -> Unit
) {
    Scaffold(
        contentWindowInsets = WindowInsets(0),
        topBar = {
            TopAppBar(
                title = { Text(text = if (uiState.creation) stringResource(R.string.create_player) else uiState.name) },
                navigationIcon = {
                    IconButton(
                        onClick = onBack
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back)
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = { onMenuToggle(!uiState.menuExpanded) }
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Menu,
                            contentDescription = stringResource(R.string.dropdown_menu)
                        )
                    }
                    DropdownMenu(
                        expanded = uiState.menuExpanded,
                        onDismissRequest = { onMenuToggle(false) },
                    ) {
                        DropdownMenuItem(
                            text = { Text("Save") },
                            onClick = onSave
                        )
                        DropdownMenuItem(
                            text = { Text("Add note") },
                            onClick = onAddNote
                        )
                    }
                }
            )
        },
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = innerPadding.calculateTopPadding(), start = 12.dp, end = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TextField(
                value = uiState.name,
                onValueChange = { onNameChange(it) },
                placeholder = { Text(
                    text = stringResource(R.string.player_name),
                    style = MaterialTheme.typography.displaySmall
                ) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                textStyle = MaterialTheme.typography.displaySmall,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )
            if (uiState.emptyNameError) {
                Text(
                    text = stringResource(R.string.empty_player_name_error),
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, bottom = 16.dp)
                )
            }
            LazyVerticalStaggeredGrid(
                columns = StaggeredGridCells.Adaptive(120.dp),
                verticalItemSpacing = 12.dp,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
            ) {
                items(uiState.notes, key = { it.id }) { note ->
                    PlayerNote(
                        text = note.name,
                        contentPadding = PaddingValues(8.dp),
                        onClick = { onNoteClick(note) }
                    )
                }
            }
        }

        if (uiState.noteToEdit != null) {
            Dialog(
                onDismissRequest = onDismissNoteDialog
            ) {
                EditNoteDialog(
                    modifier = Modifier,
                    note = uiState.noteToEdit,
                    onNoteChangeName = onNoteNameChange,
                    onDismiss = onDismissNoteDialog,
                    onSave = onNoteSave,
                    contentPadding = PaddingValues(12.dp),
                    emptyNoteNameError = uiState.emptyNoteNameError
                )
            }
        }
    }
}

@Composable
private fun EditNoteDialog(
    modifier: Modifier = Modifier,
    note: Note,
    onNoteChangeName: (String) -> Unit,
    onDismiss: () -> Unit,
    onSave: () -> Unit,
    contentPadding: PaddingValues = PaddingValues(0.dp),
    emptyNoteNameError: Boolean
) {
    Card(modifier = modifier){
        Column(Modifier.padding(contentPadding)) {
            Text(
                text = if (note.name == "") "New note" else note.name,
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            TextField(
                value = note.name,
                onValueChange = { onNoteChangeName(it) },
                placeholder = {
                    Text(
                        text = stringResource(R.string.note_name),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                textStyle = MaterialTheme.typography.bodyMedium
            )

            if (emptyNoteNameError) {
                Text(
                    text = stringResource(R.string.empty_note_name_error),
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, bottom = 16.dp)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TextButton(
                    onClick = onDismiss
                ) {
                    Text(
                        text = "Cancel",
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Button(
                    onClick = onSave
                ) {
                    Text(
                        text = "Save"
                    )
                }
            }
        }
    }
}

@PreviewLightDark
@Composable
fun CreateEditPlayerScreenPreview() {
    PlayerTrackerTheme {
        CreateEditPlayerScreen(
            modifier = Modifier.fillMaxSize(),
            uiState = CreateEditPlayerUiState(
                name = "New Player",
                emptyNameError = true,
                creation = true,
                notes = listOf(
                    Note(id = 1, name = "Fix some stuff", playerId = 0),
                    Note(id = 2, name = "Fix some stuff", playerId = 0),
                    Note(id = 3, name = "Fix some stuff", playerId = 0),
                    Note(id = 4, name = "Fix some stuff", playerId = 0),
                )
            ),
            onNameChange = { },
            onBack = { },
            onSave = { },
            onAddNote = { },
            onMenuToggle = { },
            onNoteClick = { },
            onDismissNoteDialog = { },
            onNoteNameChange = { },
            onNoteSave = { }
        )
    }
}

@PreviewLightDark
@Composable
fun CreateEditPlayerScreenWithNoteDialogPreview() {
    PlayerTrackerTheme {
        CreateEditPlayerScreen(
            modifier = Modifier.fillMaxSize(),
            uiState = CreateEditPlayerUiState(
                name = "New Player",
                emptyNameError = true,
                creation = true,
                notes = listOf(
                    Note(id = 1, name = "Fix some stuff", playerId = 0),
                    Note(id = 2, name = "Fix some stuff", playerId = 0),
                    Note(id = 3, name = "Fix some stuff", playerId = 0),
                    Note(id = 4, name = "Fix some stuff", playerId = 0),
                ),
                noteToEdit = Note(id = 3, name = "", playerId = 0)
            ),
            onNameChange = { },
            onBack = { },
            onSave = { },
            onAddNote = { },
            onMenuToggle = { },
            onNoteClick = { },
            onDismissNoteDialog = { },
            onNoteNameChange = { },
            onNoteSave = { }
        )
    }
}