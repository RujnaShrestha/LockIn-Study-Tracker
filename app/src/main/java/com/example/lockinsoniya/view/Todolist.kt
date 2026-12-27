
package com.example.lockinsoniya.view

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
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lockinsoniya.view.ui.theme.LockInSoniyaTheme
import com.example.lockinsoniya.viewmodel.TodoViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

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

    private val viewModel: TodoViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            LockInSoniyaTheme {

                LaunchedEffect(viewModel.error) {
                    viewModel.error?.let {
                        Toast.makeText(
                            this@todolist,
                            it,
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }

                TodoScreen(
                    tasks = viewModel.tasks.map {
                        TodoTask(
                            it.id,
                            it.title,
                            it.due,
                            TagColors[it.colorIndex % TagColors.size],
                            it.done
                        )
                    },
                    onAdd = viewModel::add,
                    onUpdate = viewModel::edit,
                    onToggle = viewModel::toggle,
                    onDelete = viewModel::delete,
                    onTabSelected = { index ->
                        when (index) {
                            0 -> startActivity(Intent(this@todolist, todolist::class.java))
                            1 -> startActivity(Intent(this@todolist, StudyCalendar::class.java))
                            2 -> {}
                            3 -> startActivity(Intent(this@todolist, StudyStreaks::class.java))
                            4 -> startActivity(Intent(this@todolist, StudyStatistics::class.java))
                        }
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

    var selectedTab by remember { mutableStateOf(0) }
    var title by remember { mutableStateOf("") }
    var due by remember { mutableStateOf("") }
    var editingId by remember { mutableStateOf<String?>(null) }

    val focusManager = LocalFocusManager.current

    var showDatePicker by remember { mutableStateOf(false) }

    val datePickerState = rememberDatePickerState()

    fun clearForm() {
        title = ""
        due = ""
        editingId = null
    }

    fun submit() {
        if (title.isBlank()) return

        val dueText = due.trim().ifBlank { "No due date" }
        val id = editingId

        if (id != null) {
            onUpdate(id, title.trim(), dueText)
        } else {
            onAdd(title.trim(), dueText)
        }

        clearForm()
    }

    // Calendar popup
    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = {
                showDatePicker = false
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val selectedDate =
                            datePickerState.selectedDateMillis

                        if (selectedDate != null) {
                            due = SimpleDateFormat(
                                "dd MMM yyyy",
                                Locale.getDefault()
                            ).apply {
                                timeZone = TimeZone.getTimeZone("UTC")
                            }.format(Date(selectedDate))
                        }

                        showDatePicker = false
                    }
                ) {
                    Text("OK", color = TodoInk)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDatePicker = false
                    }
                ) {
                    Text("Cancel", color = TodoMuted)
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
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
                    onClick = { clearForm() }
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            Icons.Filled.Add,
                            contentDescription = "Add task",
                            tint = Color.White,
                            modifier = Modifier.size(22.dp)
                        )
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
                        "Pending · ${tasks.count { !it.done }}",
                        selectedTab == 0,
                        Modifier.weight(1f)
                    ) {
                        selectedTab = 0
                    }

                    TabPill(
                        "Completed · ${tasks.count { it.done }}",
                        selectedTab == 1,
                        Modifier.weight(1f)
                    ) {
                        selectedTab = 1
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 140.dp)
            ) {

                items(
                    tasks.filter {
                        it.done == (selectedTab == 1)
                    },
                    key = { it.id }
                ) { task ->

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

                            if (editingId == task.id) {
                                clearForm()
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

                        Column(
                            modifier = Modifier.padding(18.dp)
                        ) {

                            Text(
                                if (editingId == null) "New task" else "Edit task",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = TodoInk
                            )

                            Spacer(Modifier.height(12.dp))

                            FormField(
                                title,
                                { title = it },
                                "Task title (required)",
                                null
                            )

                            Spacer(Modifier.height(10.dp))

                            DueDateField(
                                value = due,
                                onClick = {
                                    focusManager.clearFocus()
                                    showDatePicker = true
                                }
                            )

                            Spacer(Modifier.height(14.dp))

                            Surface(
                                shape = RoundedCornerShape(50),
                                color = TodoInk,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp),
                                onClick = {
                                    focusManager.clearFocus()
                                    submit()
                                }
                            ) {

                                Row(
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {

                                    if (editingId == null) {
                                        Icon(
                                            Icons.Filled.Add,
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(18.dp)
                                        )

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
private fun DueDateField(
    value: String,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = TodoFieldBg,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .clickable { onClick() }
    ) {

        Row(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                Icons.Outlined.CalendarToday,
                contentDescription = "Choose due date",
                tint = TodoMuted,
                modifier = Modifier.size(18.dp)
            )

            Spacer(Modifier.width(16.dp))

            Text(
                text = value.ifBlank { "Due date" },
                fontSize = 14.sp,
                color = if (value.isBlank()) TodoMuted else TodoInk
            )
        }
    }
}

@Composable
private fun TabPill(
    text: String,
    selected: Boolean,
    modifier: Modifier,
    onClick: () -> Unit
) {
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
private fun TaskCard(
    task: TodoTask,
    onToggle: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(28.dp),
        color = Color.White,
        border = BorderStroke(1.dp, TodoBorder),
        modifier = Modifier.fillMaxWidth()
    ) {

        Row(
            modifier = Modifier.padding(
                horizontal = 16.dp,
                vertical = 14.dp
            ),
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
                        Icon(
                            Icons.Filled.Check,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(14.dp)
                        )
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
                        Icon(
                            Icons.Outlined.Edit,
                            contentDescription = "Edit",
                            tint = TodoMuted,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }

                Surface(
                    shape = CircleShape,
                    color = Color.Transparent,
                    modifier = Modifier.size(32.dp),
                    onClick = onDelete
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            Icons.Outlined.Delete,
                            contentDescription = "Delete",
                            tint = TodoMuted,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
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
        placeholder = {
            Text(
                placeholder,
                fontSize = 14.sp,
                color = TodoMuted
            )
        },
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
