package com.example.lockinsoniya.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.CheckBox
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lockinsoniya.view.ui.theme.LockInSoniyaTheme

private val TodoBg = Color(0xFFFBF1DC)
private val TodoInk = Color(0xFF3B2A2A)
private val TodoMuted = Color(0xFF7A6F6A)
private val TodoBorder = Color(0xFFE6E1D8)
private val TodoFieldBg = Color(0xFFF3EFE6)
private val TagColors = listOf(
    Color(0xFFFDEFB8),
    Color(0xFFC5DCE8),
    Color(0xFFC5DCE8),
    Color(0xFFEBEAE6)
)

class todolist : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockInSoniyaTheme {
                TodoScreen()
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
    onTabSelected: (Int) -> Unit = {}
) {
    val tasks = remember {
        mutableStateListOf(
            TodoTask("1", "Finish calculus problem set", "Today · 6:00 PM", TagColors[0]),
            TodoTask("2", "Read chapter 7 – Biology", "Tomorrow", TagColors[1]),
            TodoTask("3", "Draft history essay outline", "Wed 4 Nov", TagColors[2]),
            TodoTask("4", "Prepare physics quiz notes", "Fri 6 Nov", TagColors[3])
        )
    }

    var selectedTab by remember { mutableStateOf(0) } // 0: Pending, 1: Completed
    var title by remember { mutableStateOf("") }
    var due by remember { mutableStateOf("") }
    var editingId by remember { mutableStateOf<String?>(null) }

    fun submit() {
        if (title.isBlank()) return
        val id = editingId
        if (id != null) {
            val idx = tasks.indexOfFirst { it.id == id }
            if (idx >= 0) {
                tasks[idx] = tasks[idx].copy(title = title.trim(), due = due.trim().ifBlank { "No due date" })
            }
        } else {
            tasks.add(0, TodoTask(System.currentTimeMillis().toString(), title.trim(), due.trim().ifBlank { "No due date" }, TagColors[tasks.size % TagColors.size]))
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
                Text(
                    "To-Do List",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = TodoInk
                )
                Surface(
                    shape = CircleShape,
                    color = TodoInk,
                    modifier = Modifier.size(44.dp),
                    onClick = {
                        title = ""
                        due = ""
                        editingId = null
                    }
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Filled.Add, contentDescription = "Add task", tint = Color.White, modifier = Modifier.size(22.dp))
                    }
                }
            }

            Spacer(Modifier.height(14.dp))

            Surface(
                shape = RoundedCornerShape(50),
                color = Color.White,
                border = BorderStroke(1.dp, TodoBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    TabPill(
                        text = "Pending · 5",
                        selected = selectedTab == 0,
                        modifier = Modifier.weight(1f),
                        onClick = { selectedTab = 0 }
                    )
                    TabPill(
                        text = "Completed · 12",
                        selected = selectedTab == 1,
                        modifier = Modifier.weight(1f),
                        onClick = { selectedTab = 1 }
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 140.dp)
            ) {
                items(tasks, key = { it.id }) { task ->
                    TaskCard(
                        task = task,
                        onToggle = {
                            val idx = tasks.indexOfFirst { it.id == task.id }
                            if (idx >= 0) tasks[idx] = tasks[idx].copy(done = !tasks[idx].done)
                        },
                        onEdit = {
                            title = task.title
                            due = task.due
                            editingId = task.id
                        },
                        onDelete = {
                            tasks.removeAll { it.id == task.id }
                            if (editingId == task.id) {
                                title = ""
                                due = ""
                                editingId = null
                            }
                        }
                    )
                }

                item {
                    Spacer(Modifier.height(4.dp))
                    Surface(
                        shape = RoundedCornerShape(28.dp),
                        color = Color.White,
                        border = BorderStroke(1.dp, TodoBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Text(
                                if (editingId == null) "New task" else "Edit task",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = TodoInk
                            )
                            Spacer(Modifier.height(12.dp))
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
                            Spacer(Modifier.height(14.dp))
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = TodoInk,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp),
                                onClick = { submit() }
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
            onTabSelected = onTabSelected,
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
            .height(42.dp)
            .clip(RoundedCornerShape(50))
            .background(if (selected) TodoInk else Color.Transparent)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = if (selected) Color.White else TodoMuted
        )
    }
}

@Composable
private fun TaskCard(task: TodoTask, onToggle: () -> Unit, onEdit: () -> Unit, onDelete: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(28.dp),
        color = Color.White,
        border = BorderStroke(1.dp, TodoBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = if (task.done) TodoInk else task.color,
                modifier = Modifier
                    .size(28.dp)
                    .clickable(onClick = onToggle)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    if (task.done) {
                        Icon(Icons.Filled.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                    }
                }
            }

            Spacer(Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    task.title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = TodoInk
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    task.due,
                    fontSize = 12.sp,
                    color = TodoMuted,
                    fontWeight = FontWeight.Medium
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Surface(
                    shape = CircleShape,
                    color = Color.Transparent,
                    modifier = Modifier.size(32.dp),
                    onClick = onEdit
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Outlined.Edit, contentDescription = "Edit", tint = TodoMuted, modifier = Modifier.size(16.dp))
                    }
                }
                Surface(
                    shape = CircleShape,
                    color = Color.Transparent,
                    modifier = Modifier.size(32.dp),
                    onClick = onDelete
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Outlined.Delete, contentDescription = "Delete", tint = TodoMuted, modifier = Modifier.size(16.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun FormField(value: String, onChange: (String) -> Unit, placeholder: String, leading: (@Composable () -> Unit)?) {
    TextField(
        value = value,
        onValueChange = onChange,
        placeholder = { Text(placeholder, fontSize = 14.sp, color = TodoMuted) },
        leadingIcon = leading,
        shape = RoundedCornerShape(20.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = TodoFieldBg,
            unfocusedContainerColor = TodoFieldBg,
            disabledContainerColor = TodoFieldBg,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

@Preview(showBackground = true, widthDp = 360, heightDp = 760)
@Composable
fun TodoScreenPreview() {
    LockInSoniyaTheme {
        TodoScreen()
    }
}
