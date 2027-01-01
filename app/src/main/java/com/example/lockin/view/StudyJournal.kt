package com.example.lockinsoniya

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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val JournalBg = Color(0xFFFBF1DC)
private val JournalInk = Color(0xFF111111)
private val JournalMuted = Color(0xFF8A8A99)
private val JournalYellow = Color(0xFFF9D76B)
private val JournalRed = Color(0xFFE5616B)
private val JournalTags = listOf(
    Color(0xFFF5B5D8),
    Color(0xFFADE3D8),
    Color(0xFFD4CCF5),
    Color(0xFFF9D9C0)
)

data class JournalEntry(
    val id: Int,
    val date: String,
    val text: String,
    val color: Color
)

@Composable
fun StudyJournalScreen(
    today: String = "Sun 1 Nov",
    onBack: () -> Unit = {}
) {
    val entries = remember {
        mutableStateListOf(
            JournalEntry(
                1,
                "Sat 31 Oct",
                "Struggled to focus in the morning, but the Pomodoro rounds helped me finish the history reading.",
                JournalTags[0]
            ),
            JournalEntry(
                2,
                "Fri 30 Oct",
                "Lab report submitted! Physics notes are organised by chapter now.",
                JournalTags[1]
            )
        )
    }
    var draft by remember { mutableStateOf("") }
    var editingId by remember { mutableStateOf<Int?>(null) }
    var nextId by remember { mutableIntStateOf(100) }

    fun save() {
        if (draft.isBlank()) return
        val id = editingId
        if (id != null) {
            val index = entries.indexOfFirst { it.id == id }
            if (index >= 0) entries[index] = entries[index].copy(text = draft.trim())
        } else {
            entries.add(0, JournalEntry(nextId, today, draft.trim(), JournalTags[nextId % JournalTags.size]))
            nextId++
        }
        draft = ""
        editingId = null
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(JournalBg)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                        .clickable(onClick = onBack),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = JournalInk,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Spacer(Modifier.width(14.dp))
                Text(
                    "Study Journal",
                    modifier = Modifier.weight(1f),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = JournalInk
                )
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(JournalInk)
                        .clickable {
                            draft = ""
                            editingId = null
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.Add, contentDescription = "New entry", tint = Color.White)
                }
            }

            Spacer(Modifier.height(16.dp))

            Surface(
                shape = RoundedCornerShape(28.dp),
                color = JournalYellow,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            if (editingId == null) "New entry" else "Edit entry",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = JournalInk
                        )
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(Color.White)
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(today, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = JournalInk)
                        }
                    }

                    Spacer(Modifier.height(10.dp))

                    TextField(
                        value = draft,
                        onValueChange = { draft = it },
                        placeholder = {
                            Text(
                                "Today I learned about integration by parts and fin",
                                fontSize = 13.sp,
                                color = JournalMuted
                            )
                        },
                        shape = RoundedCornerShape(20.dp),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp)
                    )

                    Spacer(Modifier.height(10.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .clip(RoundedCornerShape(50))
                            .background(JournalInk)
                            .clickable { save() },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            if (editingId == null) "Save entry" else "Update entry",
                            color = Color.White,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            Text(
                "Past entries",
                modifier = Modifier.padding(start = 4.dp),
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = JournalMuted
            )

            Spacer(Modifier.height(10.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 120.dp)
            ) {
                items(entries, key = { it.id }) { entry ->
                    EntryCard(
                        entry = entry,
                        onEdit = {
                            draft = entry.text
                            editingId = entry.id
                        },
                        onDelete = {
                            entries.removeAll { it.id == entry.id }
                            if (editingId == entry.id) {
                                editingId = null
                                draft = ""
                            }
                        }
                    )
                }
            }
        }

        BottomNavBar(
            selectedIndex = 4,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 24.dp)
        )
    }
}

@Composable
private fun EntryCard(entry: JournalEntry, onEdit: () -> Unit, onDelete: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(28.dp),
        color = Color.White,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(horizontal = 18.dp, vertical = 16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(entry.color)
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                ) {
                    Text(entry.date, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = JournalInk)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Outlined.Edit,
                        contentDescription = "Edit",
                        tint = JournalInk,
                        modifier = Modifier
                            .size(18.dp)
                            .clickable(onClick = onEdit)
                    )
                    Spacer(Modifier.width(14.dp))
                    Icon(
                        Icons.Outlined.Delete,
                        contentDescription = "Delete",
                        tint = JournalRed,
                        modifier = Modifier
                            .size(18.dp)
                            .clickable(onClick = onDelete)
                    )
                }
            }
            Spacer(Modifier.height(16.dp))
            Text(
                entry.text,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = JournalInk,
                lineHeight = 19.sp
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 760)
@Composable
fun StudyJournalPreview() {
    StudyJournalScreen()
}