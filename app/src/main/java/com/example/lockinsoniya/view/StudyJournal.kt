package com.example.lockinsoniya.view

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lockinsoniya.view.ui.theme.LockInSoniyaTheme
import com.example.lockinsoniya.viewmodel.JournalViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val JournalBg = Color(0xFFFBF1DC)
private val JournalInk = Color(0xFF3B2A2A)
private val JournalMuted = Color(0xFF7A6F6A)
private val JournalBorder = Color(0xFFE6E1D8)
private val JournalYellow = Color(0xFFFDEFB8)
private val JournalTagBlue = Color(0xFFC5DCE8)
private val JournalTagYellow = Color(0xFFFDEFB8)
private val JournalTags = listOf(JournalTagBlue, JournalTagYellow)

class StudyJournal : ComponentActivity() {
    private val viewModel: JournalViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockInSoniyaTheme {
                LaunchedEffect(viewModel.error) {
                    viewModel.error?.let { Toast.makeText(this@StudyJournal, it, Toast.LENGTH_LONG).show() }
                }
                StudyJournalScreen(
                    today = SimpleDateFormat("EEE d MMM", Locale.ENGLISH).format(Date()),
                    entries = viewModel.notes.mapIndexed { i, n ->
                        JournalEntry(n.id, n.date, n.text, JournalTags[i % JournalTags.size])
                    },
                    onAdd = viewModel::add,
                    onUpdate = viewModel::edit,
                    onDelete = viewModel::delete,
                    onBack = { finish() }
                )
            }
        }
    }
}

data class JournalEntry(
    val id: String,
    val date: String,
    val text: String,
    val color: Color
)

@Composable
fun StudyJournalScreen(
    today: String = "Sun 1 Nov",
    entries: List<JournalEntry> = emptyList(),
    onAdd: (String, String) -> Unit = { _, _ -> },
    onUpdate: (String, String) -> Unit = { _, _ -> },
    onDelete: (String) -> Unit = {},
    onBack: () -> Unit = {},
    onTabSelected: (Int) -> Unit = {}
) {
    var draft by remember { mutableStateOf("") }
    var editingId by remember { mutableStateOf<String?>(null) }

    fun clearForm() {
        draft = ""
        editingId = null
    }

    fun save() {
        if (draft.isBlank()) return
        val id = editingId
        if (id != null) onUpdate(id, draft.trim()) else onAdd(today, draft.trim())
        clearForm()
    }

    Box(modifier = Modifier.fillMaxSize().background(JournalBg)) {
        Column(modifier = Modifier.fillMaxSize().statusBarsPadding().padding(horizontal = 16.dp)) {
            Spacer(Modifier.height(16.dp))

            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = CircleShape,
                    color = Color.White,
                    border = BorderStroke(1.dp, JournalBorder),
                    modifier = Modifier.size(44.dp),
                    onClick = onBack
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = JournalInk, modifier = Modifier.size(20.dp))
                    }
                }
                Spacer(Modifier.width(14.dp))
                Text(
                    "Study Journal",
                    modifier = Modifier.weight(1f),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = JournalInk
                )
                Surface(
                    shape = CircleShape,
                    color = JournalInk,
                    modifier = Modifier.size(44.dp),
                    onClick = { clearForm() }
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Filled.Add, contentDescription = "New entry", tint = Color.White, modifier = Modifier.size(22.dp))
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            Surface(
                shape = RoundedCornerShape(28.dp),
                color = JournalYellow,
                border = BorderStroke(1.dp, JournalBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            if (editingId == null) "New entry" else "Edit entry",
                            fontSize = 16.sp, fontWeight = FontWeight.Bold, color = JournalInk
                        )
                        Surface(shape = RoundedCornerShape(50), color = Color.White, modifier = Modifier.padding(vertical = 2.dp)) {
                            Box(modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)) {
                                Text(today, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = JournalInk)
                            }
                        }
                    }

                    Spacer(Modifier.height(12.dp))

                    TextField(
                        value = draft,
                        onValueChange = { draft = it },
                        placeholder = { Text("Today I learned about integration by parts...", fontSize = 14.sp, color = JournalMuted) },
                        shape = RoundedCornerShape(20.dp),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            disabledContainerColor = Color.White,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        modifier = Modifier.fillMaxWidth().height(110.dp)
                    )

                    Spacer(Modifier.height(12.dp))

                    Surface(
                        shape = RoundedCornerShape(50),
                        color = JournalInk,
                        modifier = Modifier.fillMaxWidth().height(52.dp),
                        onClick = { save() }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                if (editingId == null) "Save entry" else "Update entry",
                                color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            Text(
                "Past entries",
                modifier = Modifier.padding(start = 4.dp),
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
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
                            onDelete(entry.id)
                            if (editingId == entry.id) clearForm()
                        }
                    )
                }
            }
        }

        BottomNavBar(
            selectedIndex = 4,
            onTabSelected = onTabSelected,
            modifier = Modifier.align(Alignment.BottomCenter).navigationBarsPadding().padding(bottom = 24.dp)
        )
    }
}

@Composable
private fun EntryCard(entry: JournalEntry, onEdit: () -> Unit, onDelete: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(28.dp),
        color = Color.White,
        border = BorderStroke(1.dp, JournalBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(shape = RoundedCornerShape(50), color = entry.color) {
                    Box(modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)) {
                        Text(entry.date, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = JournalInk)
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Surface(shape = CircleShape, color = Color.Transparent, modifier = Modifier.size(32.dp), onClick = onEdit) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Outlined.Edit, contentDescription = "Edit", tint = JournalMuted, modifier = Modifier.size(16.dp))
                        }
                    }
                    Surface(shape = CircleShape, color = Color.Transparent, modifier = Modifier.size(32.dp), onClick = onDelete) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Outlined.Delete, contentDescription = "Delete", tint = JournalMuted, modifier = Modifier.size(16.dp))
                        }
                    }
                }
            }

            Spacer(Modifier.height(10.dp))

            Text(entry.text, fontSize = 14.sp, color = JournalInk, lineHeight = 20.sp)
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 760)
@Composable
fun StudyJournalPreview() {
    LockInSoniyaTheme {
        StudyJournalScreen()
    }
}