package com.example.lockinsoniya.view

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.outlined.CalendarToday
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lockinsoniya.view.ui.theme.LockInSoniyaTheme
import com.example.lockinsoniya.viewmodel.TodoViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

private val TodoBg = Color(0xFFF9F7F2)
private val TodoInk = Color(0xFF3B2A2A)
private val TodoMuted = Color(0xFF7A6F6A)
private val TodoBorder = Color(0xFFE6E1D8)
private val TodoField = Color(0xFFF8ECEA)
private val TodoNavBlue = Color(0xFFC5DCE8)
private val TagColors = listOf(
    Color(0xFFFDEFB8),
    Color(0xFFC5DCE8),
    Color(0xFFE3F0FA),
    Color(0xFFEBE6DF)
)

class todolist : ComponentActivity() {
    private val viewModel: TodoViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockInSoniyaTheme {
                LaunchedEffect(viewModel.error) {
                    viewModel.error?.let { Toast.makeText(this@todolist, it, Toast.LENGTH_LONG).show() }
                }
                TodoScreen(
                    tasks = viewModel.tasks.map {
                        TodoTask(it.id, it.title, it.due, TagColors[it.colorIndex % TagColors.size], it.done)
                    },
                    onAdd = viewModel::add,
                    onUpdate = viewModel::edit,
                    onToggle = viewModel::toggle,
                    onDelete = viewModel::delete,
                    onTabSelected = { index ->
                        if (index == 3) startActivity(Intent(this@todolist, StudyStreaks::class.java))
                        if (index == 4) startActivity(Intent(this@todolist, StudyJournal::class.java))
                        if (index == 1) startActivity(Intent(this@todolist, StudyCalendar::class.java))
                    }
                )
            }
        }
    }
}

data class TodoTask(
    val id: String,
    val title: String,
    val due: String,
    val color: Color,
    val done: Boolean = false
)

@Composable
fun TodoScreen(
    tasks: List<TodoTask> = emptyList(),
    onAdd: (String, String) -> Unit = { _, _ -> },
    onUpdate: (String, String, String) -> Unit = { _, _, _ -> },
    onToggle: (String) -> Unit = {},
    onDelete: (String) -> Unit = {},
    onTabSelected: (Int) -> Unit = {}
) {
    var showCompleted by remember { mutableStateOf(false) }
    var title by remember { mutableStateOf("") }
    var due by remember { mutableStateOf("") }
    var editingId by remember { mutableStateOf<String?>(null) }

    val pendingCount = tasks.count { !it.done }
    val doneCount = tasks.count { it.done }
    val visible = tasks.filter { it.done == showCompleted }

    fun clearForm() {
        title = ""
        due = ""
        editingId = null
    }

    fun submit() {
        if (title.isBlank()) return
        val dueText = due.trim().ifEmpty { "No due date" }
        val id = editingId
        if (id != null) onUpdate(id, title.trim(), dueText) else onAdd(title.trim(), dueText)
        clearForm()
    }

    Box(modifier = Modifier.fillMaxSize().background(TodoBg)) {
        Column(modifier = Modifier.fillMaxSize().statusBarsPadding().padding(horizontal = 14.dp)) {
            Spacer(Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("To-Do List", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = TodoInk)
                Box(
                    modifier = Modifier.size(40.dp).clip(CircleShape).background(TodoInk).clickable { clearForm() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.Add, contentDescription = "New task", tint = Color.White)
                }
            }
            Spacer(Modifier.height(14.dp))
            Surface(
                shape = RoundedCornerShape(50),
                color = Color.White,
                border = BorderStroke(1.dp, TodoBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(modifier = Modifier.padding(4.dp)) {
                    TabPill("Pending · $pendingCount", !showCompleted, Modifier.weight(1f)) { showCompleted = false }
                    TabPill("Completed · $doneCount", showCompleted, Modifier.weight(1f)) { showCompleted = true }
                }
            }
            Spacer(Modifier.height(12.dp))
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 120.dp)
            ) {
                items(visible, key = { it.id }) { task ->
                    TaskCard(
                        task = task,
                        onToggle = { onToggle(task.id) },
                        onEdit = {
                            title = task.title
                            due = task.due
                            editingId = task.id
                        },
                        onDelete = {
                            onDelete(task.id)
                            if (editingId == task.id) clearForm()
                        }
                    )
                }
                item {
                    Spacer(Modifier.height(4.dp))
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = Color.White,
                        border = BorderStroke(1.5.dp, TodoInk),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                if (editingId == null) "New task" else "Edit task",
                                fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TodoInk
                            )
                            Spacer(Modifier.height(10.dp))
                            FormField(title, { title = it }, "Task title (required)")
                            Spacer(Modifier.height(8.dp))
                            DateField(due) { due = it }
                            Spacer(Modifier.height(10.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(44.dp)
                                    .clip(RoundedCornerShape(50))
                                    .background(TodoInk)
                                    .clickable { submit() },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    if (editingId == null) "+ Add task" else "Save task",
                                    color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
        BottomNavBar(
            selectedIndex = 2,
            selectedColor = TodoNavBlue,
            borderColor = TodoBorder,
            onTabSelected = onTabSelected,
            modifier = Modifier.align(Alignment.BottomCenter).navigationBarsPadding().padding(bottom = 20.dp)
        )
    }
}

@Composable
private fun TabPill(text: String, selected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    Box(
        modifier = modifier
            .height(34.dp)
            .clip(RoundedCornerShape(50))
            .background(if (selected) TodoInk else Color.Transparent)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text, fontSize = 11.sp, fontWeight = FontWeight.Bold,
            color = if (selected) Color.White else TodoInk, textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun TaskCard(task: TodoTask, onToggle: () -> Unit, onEdit: () -> Unit, onDelete: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = Color.White,
        border = BorderStroke(1.dp, TodoBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(24.dp).clip(CircleShape).background(task.color).clickable(onClick = onToggle),
                contentAlignment = Alignment.Center
            ) {
                if (task.done) {
                    Icon(Icons.Filled.Check, contentDescription = "Completed", tint = TodoInk, modifier = Modifier.size(14.dp))
                }
            }
            Spacer(Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(task.title, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = TodoInk)
                Text(task.due, fontSize = 10.sp, color = TodoMuted)
            }
            Icon(
                Icons.Outlined.Edit, contentDescription = "Edit", tint = TodoInk,
                modifier = Modifier.size(16.dp).clickable(onClick = onEdit)
            )
            Spacer(Modifier.width(10.dp))
            Icon(
                Icons.Outlined.Delete, contentDescription = "Delete", tint = TodoInk,
                modifier = Modifier.size(16.dp).clickable(onClick = onDelete)
            )
        }
    }
}

@Composable
private fun FormField(value: String, onChange: (String) -> Unit, placeholder: String, trailingIcon: (@Composable () -> Unit)? = null) {
    TextField(
        value = value,
        onValueChange = onChange,
        singleLine = true,
        placeholder = { Text(placeholder, fontSize = 12.sp, color = TodoMuted) },
        trailingIcon = trailingIcon,
        shape = RoundedCornerShape(4.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = TodoField,
            unfocusedContainerColor = TodoField,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
private fun DateField(value: String, onPick: (String) -> Unit) {
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current

    Box(modifier = Modifier.fillMaxWidth()) {
        FormField(
            value = value,
            onChange = {},
            placeholder = "Due date",
            trailingIcon = {
                Icon(
                    Icons.Outlined.CalendarToday,
                    contentDescription = "Select due date",
                    tint = TodoMuted,
                    modifier = Modifier.size(18.dp)
                )
            }
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .clickable {
                    focusManager.clearFocus()
                    val now = Calendar.getInstance()
                    DatePickerDialog(
                        context,
                        { _, year, month, day ->
                            val picked = Calendar.getInstance()
                            picked.set(year, month, day)
                            onPick(SimpleDateFormat("EEE d MMM yyyy", Locale.getDefault()).format(picked.time))
                        },
                        now.get(Calendar.YEAR),
                        now.get(Calendar.MONTH),
                        now.get(Calendar.DAY_OF_MONTH)
                    ).show()
                }
        )
    }
}
@Preview(showBackground = true, widthDp = 360, heightDp = 760)
@Composable
fun TodoScreenPreview() {
    LockInSoniyaTheme {
        TodoScreen(
            tasks = listOf(
                TodoTask("1", "Finish calculus problem set", "Today · 6:00 PM", TagColors[0]),
                TodoTask("2", "Read chapter 7 – Biology", "Tomorrow", TagColors[1]),
                TodoTask("3", "Draft history essay outline", "Wed 4 Nov", TagColors[2]),
                TodoTask("4", "Prepare physics quiz notes", "Fri 6 Nov", TagColors[3]),
                TodoTask("5", "Submit lab report", "Mon 2 Nov", TagColors[1], true)
            )
        )
    }
}