package com.example.lockinsoniya

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val TodoBg = Color(0xFFEEEEF8)
private val TodoInk = Color(0xFF111111)
private val TodoMuted = Color(0xFF8A8A99)
private val TodoField = Color(0xFFEEEEF8)
private val TodoRed = Color(0xFFE5616B)
private val TagColors = listOf(
    Color(0xFFF2B8BE),
    Color(0xFFF9D9C0),
    Color(0xFFD4CCF5),
    Color(0xFFADE3D8)
)

data class TodoTask(
    val id: Int,
    val title: String,
    val due: String,
    val color: Color,
    val done: Boolean = false
)

@Composable
fun TodoScreen() {
    val tasks = remember {
        mutableStateListOf(
            TodoTask(1, "Finish calculus problem set", "Today · 6:00 PM", TagColors[0]),
            TodoTask(2, "Read chapter 7 – Biology", "Tomorrow", TagColors[1]),
            TodoTask(3, "Draft history essay outline", "Wed 4 Nov", TagColors[2]),
            TodoTask(4, "Prepare physics quiz notes", "Fri 6 Nov", TagColors[3]),
            TodoTask(5, "Submit lab report", "Mon 2 Nov", TagColors[1], true)
        )
    }
    var showCompleted by remember { mutableStateOf(false) }
    var title by remember { mutableStateOf("") }
    var due by remember { mutableStateOf("") }
    var editingId by remember { mutableStateOf<Int?>(null) }
    var nextId by remember { mutableIntStateOf(100) }

    val pendingCount = tasks.count { !it.done }
    val doneCount = tasks.count { it.done }
    val visible = tasks.filter { it.done == showCompleted }

    fun submit() {
        if (title.isBlank()) return
        val id = editingId
        if (id != null) {
            val index = tasks.indexOfFirst { it.id == id }
            if (index >= 0) tasks[index] = tasks[index].copy(title = title.trim(), due = due.trim())
        } else {
            tasks.add(
                TodoTask(
                    nextId,
                    title.trim(),
                    due.trim().ifEmpty { "No due date" },
                    TagColors[nextId % TagColors.size]
                )
            )
            nextId++
        }
        title = ""
        due = ""
        editingId = null
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(TodoBg)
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
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("To-Do List", fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, color = TodoInk)
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(TodoInk)
                        .clickable {
                            title = ""
                            due = ""
                            editingId = null
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.Add, contentDescription = "New task", tint = Color.White)
                }
            }

            Spacer(Modifier.height(16.dp))

            Surface(shape = RoundedCornerShape(50), color = Color.White, modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.padding(4.dp)) {
                    TabPill("Pending · $pendingCount", !showCompleted, Modifier.weight(1f)) { showCompleted = false }
                    TabPill("Completed · $doneCount", showCompleted, Modifier.weight(1f)) { showCompleted = true }
                }
            }

            Spacer(Modifier.height(12.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(bottom = 120.dp)
            ) {
                items(visible, key = { it.id }) { task ->
                    TaskCard(
                        task = task,
                        onToggle = {
                            val index = tasks.indexOfFirst { it.id == task.id }
                            if (index >= 0) tasks[index] = task.copy(done = !task.done)
                        },
                        onEdit = {
                            title = task.title
                            due = task.due
                            editingId = task.id
                        },
                        onDelete = {
                            tasks.removeAll { it.id == task.id }
                            if (editingId == task.id) {
                                editingId = null
                                title = ""
                                due = ""
                            }
                        }
                    )
                }

                item {
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = Color.White,
                        border = BorderStroke(2.dp, TodoInk),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                if (editingId == null) "New task" else "Edit task",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = TodoInk
                            )
                            Spacer(Modifier.height(10.dp))
                            FormField(
                                value = title,
                                onChange = { title = it },
                                placeholder = "Task title (required)",
                                leading = null
                            )
                            Spacer(Modifier.height(10.dp))
                            FormField(
                                value = due,
                                onChange = { due = it },
                                placeholder = "Due date",
                                leading = {
                                    Icon(
                                        Icons.Outlined.CalendarToday,
                                        contentDescription = null,
                                        tint = TodoMuted,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            )
                            Spacer(Modifier.height(10.dp))
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = TodoInk,
                                onClick = { submit() },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    if (editingId == null) {
                                        Icon(Icons.Filled.Add, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                                        Spacer(Modifier.width(8.dp))
                                    }
                                    Text(
                                        if (editingId == null) "Add task" else "Save task",
                                        color = Color.White,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        BottomNavBar(
            selectedIndex = 2,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 24.dp)
        )
    }
}

@Composable
private fun TabPill(text: String, selected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    Box(
        modifier = modifier
            .height(40.dp)
            .clip(RoundedCornerShape(50))
            .background(if (selected) TodoInk else Color.Transparent)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = if (selected) Color.White else TodoInk,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun TaskCard(task: TodoTask, onToggle: () -> Unit, onEdit: () -> Unit, onDelete: () -> Unit) {
    Surface(shape = RoundedCornerShape(24.dp), color = Color.White, modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(task.color)
                    .clickable(onClick = onToggle),
                contentAlignment = Alignment.Center
            ) {
                if (task.done) {
                    Icon(Icons.Filled.Check, contentDescription = "Completed", tint = TodoInk, modifier = Modifier.size(16.dp))
                }
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(task.title, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TodoInk)
                Text(task.due, fontSize = 11.sp, color = TodoMuted)
            }
            Icon(
                Icons.Outlined.Edit,
                contentDescription = "Edit",
                tint = TodoInk,
                modifier = Modifier
                    .size(20.dp)
                    .clickable(onClick = onEdit)
            )
            Spacer(Modifier.width(14.dp))
            Icon(
                Icons.Outlined.Delete,
                contentDescription = "Delete",
                tint = TodoRed,
                modifier = Modifier
                    .size(20.dp)
                    .clickable(onClick = onDelete)
            )
        }
    }
}

@Composable
private fun FormField(
    value: String,
    onChange: (String) -> Unit,
    placeholder: String,
    leading: (@Composable () -> Unit)?
) {
    TextField(
        value = value,
        onValueChange = onChange,
        singleLine = true,
        placeholder = { Text(placeholder, fontSize = 13.sp, color = TodoMuted) },
        leadingIcon = leading,
        shape = RoundedCornerShape(16.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = TodoField,
            unfocusedContainerColor = TodoField,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

@Preview(showBackground = true, widthDp = 360, heightDp = 760)
@Composable
fun TodoScreenPreview() {
    TodoScreen()
}