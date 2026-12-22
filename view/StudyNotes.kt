package com.example.lockinkashyabi.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lockinkashyabi.ui.theme.LockInColors

data class StudyNote(
    val title: String,
    val subject: String,
    val preview: String,
    val files: List<String>
)

private val sampleNotes = listOf(
    StudyNote(
        "Integration by parts", "Calculus",
        "u-substitution vs parts, LIATE rule, worked examples from lecture 9.",
        listOf("lecture-9.pdf")
    ),
    StudyNote(
        "Cell respiration", "Biology",
        "Glycolysis · Krebs · ETC. Remember ATP yield per stage.",
        listOf("diagram.png", "summary.docx")
    ),
    StudyNote(
        "Cold War timeline", "History",
        "Key events 1947–1991, grouped by decade for the essay.",
        emptyList()
    )
)

@Composable
fun StudyNotesScreen(onBack: () -> Unit, onAddNote: () -> Unit = {}) {
    var query by remember { mutableStateOf("") }
    var filter by remember { mutableStateOf("All") }

    val visible = sampleNotes.filter {
        (filter == "All" || it.subject == filter) &&
            (query.isBlank() || it.title.contains(query, true) || it.preview.contains(query, true))
    }

    Column(
        Modifier.fillMaxSize().background(LockInColors.Background).statusBarsPadding().navigationBarsPadding()
    ) {
        ScreenHeader(
            title = "Study Notes",
            onBack = onBack,
            trailing = { SmallCircleButton(Icons.Filled.Add, "Add note", onAddNote) }
        )
        SearchField(query, { query = it }, "Search notes")
        Spacer(Modifier.height(12.dp))
        FilterChipRow(listOf("All", "Calculus", "Biology", "History"), filter) { filter = it }
        Spacer(Modifier.height(12.dp))

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(visible, key = { it.title }) { note ->
                LockInCard {
                    Row {
                        Text(
                            note.title,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = LockInColors.Brown,
                            modifier = Modifier.weight(1f)
                        )
                        Pill(note.subject, if (note.subject == "Biology") LockInColors.Yellow else LockInColors.Blue)
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(note.preview, fontSize = 12.sp, color = LockInColors.Muted)
                    if (note.files.isNotEmpty()) {
                        Spacer(Modifier.height(10.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            note.files.forEach {
                                Box(
                                    Modifier
                                        .background(LockInColors.Background, RoundedCornerShape(8.dp))
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) { Text(it, fontSize = 10.sp, color = LockInColors.Brown) }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun StudyNotesPreview() {
    MaterialTheme {
        StudyNotesScreen(onBack = {})
    }
}
