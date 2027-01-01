package com.example.lockinkashyabi.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lockinkashyabi.model.StudyNoteModel
import com.example.lockinkashyabi.ui.theme.LockInColors
import com.example.lockinkashyabi.viewmodel.StudyNotesUiState
import com.example.lockinkashyabi.viewmodel.StudyNotesViewModel

@Composable
fun StudyNotesScreen(
    onBack: () -> Unit,
    onAddNote: () -> Unit = {},
    onSelectTab: (Int) -> Unit = {},
    viewModel: StudyNotesViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()
    StudyNotesScreenContent(
        state = state,
        onBack = onBack,
        onQueryChange = viewModel::onQueryChange,
        onFilterChange = viewModel::onFilterChange,
        onOpenAdd = viewModel::openAddDialog,
        onCloseAdd = viewModel::closeAddDialog,
        onTitleChange = viewModel::onNewTitleChange,
        onSubjectChange = viewModel::onNewSubjectChange,
        onPreviewChange = viewModel::onNewPreviewChange,
        onAddNote = viewModel::addNote,
        onDeleteNote = viewModel::deleteNote,
        onSelectTab = onSelectTab
    )
}

@Composable
fun StudyNotesScreenContent(
    state: StudyNotesUiState,
    onBack: () -> Unit,
    onQueryChange: (String) -> Unit,
    onFilterChange: (String) -> Unit,
    onOpenAdd: () -> Unit,
    onCloseAdd: () -> Unit,
    onTitleChange: (String) -> Unit,
    onSubjectChange: (String) -> Unit,
    onPreviewChange: (String) -> Unit,
    onAddNote: () -> Unit,
    onDeleteNote: (String) -> Unit,
    onSelectTab: (Int) -> Unit = {}
) {
    val visible = state.notes.filter {
        (state.filter == "All" || it.subject.equals(state.filter, ignoreCase = true)) &&
            (state.query.isBlank() || it.title.contains(state.query, true) || it.preview.contains(state.query, true))
    }

    Column(
        Modifier
            .fillMaxSize()
            .background(LockInColors.Background)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        ScreenHeader(
            title = "Study Notes",
            onBack = onBack,
            trailing = { SmallCircleButton(Icons.Filled.Add, "Add note", onOpenAdd) }
        )
        SearchField(state.query, onQueryChange, "Search notes")
        Spacer(Modifier.height(12.dp))
        FilterChipRow(listOf("All", "Calculus", "Biology", "History"), state.filter, onFilterChange)
        Spacer(Modifier.height(12.dp))

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(visible, key = { it.id }) { note ->
                LockInCard {
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                note.title,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = LockInColors.Brown,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(Modifier.width(8.dp))
                            val (badgeBg, badgeFg) = when (note.subject.lowercase()) {
                                "calculus" -> LockInColors.Brown to Color.White
                                "biology" -> LockInColors.Yellow to LockInColors.Brown
                                else -> LockInColors.Blue to LockInColors.Brown
                            }
                            Pill(note.subject, badgeBg, badgeFg)
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(
                            note.preview,
                            fontSize = 12.sp,
                            color = LockInColors.Muted,
                            lineHeight = 16.sp
                        )
                        if (note.files.isNotEmpty()) {
                            Spacer(Modifier.height(10.dp))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                note.files.forEach { fileName ->
                                    Box(
                                        Modifier
                                            .background(LockInColors.Background, RoundedCornerShape(8.dp))
                                            .padding(horizontal = 8.dp, vertical = 4.dp)
                                    ) {
                                        Text(
                                            fileName,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = LockInColors.Brown
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        LockInBottomBar(selectedIndex = 0, onSelectIndex = onSelectTab)
    }

    if (state.showAddDialog) {
        AlertDialog(
            onDismissRequest = onCloseAdd,
            title = { Text("New Study Note", color = LockInColors.Brown, fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = state.newTitle,
                        onValueChange = onTitleChange,
                        label = { Text("Title (e.g. Integrals)") },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = lockInFieldColors()
                    )
                    OutlinedTextField(
                        value = state.newSubject,
                        onValueChange = onSubjectChange,
                        label = { Text("Subject (Calculus, Biology, History)") },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = lockInFieldColors()
                    )
                    OutlinedTextField(
                        value = state.newPreview,
                        onValueChange = onPreviewChange,
                        label = { Text("Preview / Summary") },
                        singleLine = false,
                        shape = RoundedCornerShape(12.dp),
                        colors = lockInFieldColors()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = onAddNote,
                    colors = ButtonDefaults.buttonColors(containerColor = LockInColors.Brown)
                ) {
                    Text("Add")
                }
            },
            dismissButton = {
                TextButton(onClick = onCloseAdd) { Text("Cancel", color = LockInColors.Brown) }
            },
            containerColor = LockInColors.Card
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun StudyNotesPreview() {
    MaterialTheme {
        StudyNotesScreenContent(
            state = StudyNotesUiState(
                notes = listOf(
                    StudyNoteModel(
                        "1",
                        "Integration by parts",
                        "Calculus",
                        "u-substitution vs parts, LIATE rule, worked examples from Lecture 9.",
                        listOf("lecture-9.pdf")
                    ),
                    StudyNoteModel(
                        "2",
                        "Cell respiration",
                        "Biology",
                        "Glycolysis · Krebs · ETC. Remember ATP yield per stage.",
                        listOf("diagram.png", "summary.docx")
                    ),
                    StudyNoteModel(
                        "3",
                        "Cold War timeline",
                        "History",
                        "Key events 1947–1991, grouped by decade for the essay.",
                        emptyList()
                    )
                )
            ),
            onBack = {},
            onQueryChange = {},
            onFilterChange = {},
            onOpenAdd = {},
            onCloseAdd = {},
            onTitleChange = {},
            onSubjectChange = {},
            onPreviewChange = {},
            onAddNote = {},
            onDeleteNote = {}
        )
    }
}
