package com.example.lockin_apekshya.view

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import com.google.firebase.auth.FirebaseAuth
import com.example.lockin_apekshya.model.TaskModel
import com.example.lockin_apekshya.repo.DashboardRepoImpl
import com.example.lockin_apekshya.repo.UserRepoImpl
import com.example.lockin_apekshya.viewmodel.DashboardViewModel
import com.example.lockin_apekshya.viewmodel.UserViewModel
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.TaskAlt
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lockin_apekshya.ui.theme.LockInTheme

class DashboardActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockInTheme {
                DashboardScreen()
            }
        }
    }
}

// Colors used in design
private val CreamBg = Color(0xFFFAF7F2)
private val DarkEspresso = Color(0xFF382C2A)
private val SoftYellow = Color(0xFFFFEEA9)
private val SoftBlue = Color(0xFFCBE3EF)
private val TextGrey = Color(0xFF7A736E)
private val BorderGrey = Color(0xFFEFE8DD)

@Composable
fun DashboardScreen(
    modifier: Modifier = Modifier
) {
    // previews cannot use Firebase
    val preview = androidx.compose.ui.platform.LocalInspectionMode.current
    val uid = if (preview) null else FirebaseAuth.getInstance().currentUser?.uid
    val viewModel = remember { if (preview) null else DashboardViewModel(DashboardRepoImpl()) }
    var name by remember { mutableStateOf("Student") }
    var tasks by remember { mutableStateOf(emptyList<TaskModel>()) }
    var sessions by remember { mutableStateOf(emptyMap<String, Int>()) }

    LaunchedEffect(uid) {
        if (uid != null) {
            UserViewModel(UserRepoImpl()).getUserById(uid) { _, _, user ->
                if (!user?.firstName.isNullOrBlank()) name = user!!.firstName
            }
            viewModel?.getTasks(uid) { tasks = it }
            viewModel?.getSessions(uid) { sessions = it }
        }
    }
    val minutes = viewModel?.todayMinutes(sessions) ?: 0
    val streak = viewModel?.streak(sessions) ?: 0

    var panel by remember { mutableStateOf("") } // which popup is open
    var query by remember { mutableStateOf("") }
    val appContext = androidx.compose.ui.platform.LocalContext.current
    fun open(screen: Class<*>) {
        appContext.startActivity(android.content.Intent(appContext, screen))
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(CreamBg)
    ) {
        // Main scrollable content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(top = 16.dp, bottom = 110.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            HeaderSection(name, onSearch = { panel = "search" }, onBell = { panel = "notifications" })
            TodayStudyCard(minutes)
            StreakAndTasksRow(streak, tasks.count { it.done }, tasks.size)
            TodayTasksCard(
                tasks = tasks,
                onAdd = { title -> if (uid != null) viewModel?.addTask(uid, title) },
                onToggle = { task -> if (uid != null) viewModel?.setDone(uid, task.id, !task.done) }
            )
            val context = androidx.compose.ui.platform.LocalContext.current
            StartStudySessionButton {
                context.startActivity(android.content.Intent(context, StudyTimerActivity::class.java))
            }
        }

        // Floating Bottom Navigation Bar
        FloatingBottomNavigation(
            onTimer = { open(StudyTimerActivity::class.java) },
            onTasks = { panel = "tasks" },
            onReport = { panel = "report" },
            onMore = { panel = "more" },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 24.dp)
        )
    }

    if (panel.isNotEmpty()) AlertDialog(
        onDismissRequest = { panel = "" },
        confirmButton = { TextButton(onClick = { panel = "" }) { Text("Close") } },
        title = {
            Text(when (panel) {
                "search" -> "Search tasks"
                "notifications" -> "Notifications"
                "tasks" -> "All tasks"
                "report" -> "Study report"
                else -> "More"
            })
        },
        text = {
            Column(
                Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                when (panel) {
                    "search" -> {
                        OutlinedTextField(query, { query = it }, label = { Text("Task name") })
                        val found = tasks.filter { it.title.contains(query, ignoreCase = true) }
                        if (found.isEmpty()) Text("No tasks found")
                        found.forEach { Text((if (it.done) "✓ " else "• ") + it.title) }
                    }
                    "notifications" -> {
                        val left = tasks.filter { !it.done }
                        if (minutes == 0) Text("You have not studied today.")
                        Text("${left.size} task(s) left")
                        left.forEach { Text("• " + it.title) }
                    }
                    "tasks" -> {
                        if (tasks.isEmpty()) Text("No tasks yet")
                        tasks.forEach { task ->
                            TextButton(onClick = {
                                if (uid != null) viewModel?.setDone(uid, task.id, !task.done)
                            }) { Text((if (task.done) "✓ " else "○ ") + task.title) }
                        }
                    }
                    "report" -> {
                        val total = sessions.values.sum()
                        Text("Today: $minutes min")
                        Text("All time: ${total / 60}h ${total % 60}m")
                        Text("Streak: $streak day(s)")
                        sessions.toSortedMap(reverseOrder()).entries.take(7).forEach {
                            Text("${it.key}: ${it.value} min")
                        }
                    }
                    else -> {
                        TextButton(onClick = { open(PomodoroActivity::class.java) }) { Text("Pomodoro") }
                        TextButton(onClick = { open(AdminDashboardActivity::class.java) }) { Text("Admin dashboard") }
                    }
                }
            }
        }
    )
}

@Composable
private fun HeaderSection(name: String, onSearch: () -> Unit, onBell: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // User Info (Avatar + Name)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Profile Avatar Circle (Yellow background with Dark Espresso 'A')
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(SoftYellow),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = name.take(1).uppercase(),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkEspresso
                )
            }

            Column {
                Text(
                    text = "Hello, $name!",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkEspresso
                )
                Text(
                    text = "Ready to lock in?",
                    fontSize = 14.sp,
                    color = TextGrey
                )
            }
        }

        // Action Buttons (Search & Notification)
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            HeaderIconButton(
                onClick = onSearch
            ) {
                Icon(
                    imageVector = Icons.Outlined.Search,
                    contentDescription = "Search",
                    tint = DarkEspresso,
                    modifier = Modifier.size(20.dp)
                )
            }

            HeaderIconButton(
                onClick = onBell
            ) {
                Icon(
                    imageVector = Icons.Outlined.Notifications,
                    contentDescription = "Notifications",
                    tint = DarkEspresso,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Composable
private fun HeaderIconButton(
    onClick: () -> Unit,
    content: @Composable () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = Color.White,
        shadowElevation = 2.dp,
        modifier = Modifier.size(44.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            content()
        }
    }
}

@Composable
private fun TodayStudyCard(minutes: Int) {
    val progress = (minutes / 240f).coerceAtMost(1f) // 4 hour goal
    Surface(
        shape = RoundedCornerShape(28.dp),
        color = SoftBlue,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Text details
                Column {
                    Text(
                        text = "Today’s study",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = DarkEspresso
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${minutes / 60}h ${minutes % 60}m",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkEspresso
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "of 4h daily goal",
                        fontSize = 13.sp,
                        color = DarkEspresso.copy(alpha = 0.7f)
                    )
                }

                // Donut Chart showing 67%
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(80.dp)
                ) {
                    Canvas(modifier = Modifier.size(76.dp)) {
                        val strokeWidth = 10.dp.toPx()
                        // Background track
                        drawCircle(
                            color = Color.White,
                            style = Stroke(width = strokeWidth)
                        )
                        // Progress arc (67%)
                        drawArc(
                            color = DarkEspresso,
                            startAngle = -90f,
                            sweepAngle = progress * 360f,
                            useCenter = false,
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                        )
                    }
                    Text(
                        text = "${(progress * 100).toInt()}%",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkEspresso
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Bottom Horizontal Progress Bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(12.dp)
                    .clip(CircleShape)
                    .background(Color.White)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(progress)
                        .height(12.dp)
                        .clip(CircleShape)
                        .background(DarkEspresso)
                )
            }
        }
    }
}

@Composable
private fun StreakAndTasksRow(streak: Int, done: Int, total: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Study streak Card (Soft Yellow)
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = SoftYellow,
            modifier = Modifier.weight(1f)
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.LocalFireDepartment,
                    contentDescription = null,
                    tint = DarkEspresso,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = if (streak == 1) "1 day" else "$streak days",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkEspresso
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Study streak",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = DarkEspresso.copy(alpha = 0.7f)
                )
            }
        }

        // Tasks completed Card (White with Border)
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = Color.White,
            border = BorderStroke(1.dp, BorderGrey),
            modifier = Modifier.weight(1f)
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.TaskAlt,
                    contentDescription = null,
                    tint = DarkEspresso,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "$done / $total",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkEspresso
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Tasks completed",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextGrey
                )
            }
        }
    }
}

@Composable
private fun TodayTasksCard(
    tasks: List<TaskModel>,
    onAdd: (String) -> Unit,
    onToggle: (TaskModel) -> Unit
) {
    var newTask by remember { mutableStateOf("") }
    var showAll by remember { mutableStateOf(false) }
    Surface(
        shape = RoundedCornerShape(28.dp),
        color = Color.White,
        border = BorderStroke(1.dp, BorderGrey),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Card Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Today’s tasks",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkEspresso
                )
                Text(
                    text = if (showAll) "Show less" else "See all",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextGrey,
                    modifier = Modifier.clickable { showAll = !showAll }
                )
            }

            // Task List
            (if (showAll) tasks else tasks.take(3)).forEach { task ->
                TaskItem(
                    badgeColor = if (task.done) DarkEspresso else SoftYellow,
                    title = task.title,
                    subtitle = if (task.done) "Done" else "Tap circle when done",
                    isCompleted = task.done,
                    onToggle = { onToggle(task) }
                )
            }
            OutlinedTextField(
                value = newTask,
                onValueChange = { newTask = it },
                label = { Text("New task") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            TextButton(onClick = {
                if (newTask.isNotBlank()) {
                    onAdd(newTask.trim())
                    newTask = ""
                }
            }) { Text("Add task", color = DarkEspresso) }
        }
    }
}

@Composable
private fun TaskItem(
    badgeColor: Color,
    title: String,
    subtitle: String,
    isCompleted: Boolean,
    onToggle: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        // Circle indicator
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(badgeColor)
                .clickable { onToggle() },
            contentAlignment = Alignment.Center
        ) {
            if (isCompleted) {
                Icon(
                    imageVector = Icons.Outlined.Check,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        // Task details
        Column {
            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = DarkEspresso
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                fontSize = 13.sp,
                color = TextGrey
            )
        }
    }
}

@Composable
private fun StartStudySessionButton(onStart: () -> Unit) {
    Surface(
        onClick = onStart,
        shape = CircleShape,
        color = DarkEspresso,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxSize()
        ) {
            Icon(
                imageVector = Icons.Default.PlayArrow,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Start study session",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun FloatingBottomNavigation(
    onTimer: () -> Unit,
    onTasks: () -> Unit,
    onReport: () -> Unit,
    onMore: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(32.dp),
        color = Color.White,
        shadowElevation = 8.dp,
        modifier = modifier.padding(horizontal = 24.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Selected Home tab (Soft Blue background)
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(SoftBlue),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.Home,
                    contentDescription = "Home",
                    tint = DarkEspresso,
                    modifier = Modifier.size(22.dp)
                )
            }

            // Navigation icons
            IconButton(onClick = onTimer) {
                Icon(
                    imageVector = Icons.Outlined.Schedule,
                    contentDescription = "Timer",
                    tint = TextGrey,
                    modifier = Modifier.size(22.dp)
                )
            }

            IconButton(onClick = onTasks) {
                Icon(
                    imageVector = Icons.Outlined.TaskAlt,
                    contentDescription = "Tasks",
                    tint = TextGrey,
                    modifier = Modifier.size(22.dp)
                )
            }

            IconButton(onClick = onReport) {
                Icon(
                    imageVector = Icons.Outlined.BarChart,
                    contentDescription = "Analytics",
                    tint = TextGrey,
                    modifier = Modifier.size(22.dp)
                )
            }

            IconButton(onClick = onMore) {
                Icon(
                    imageVector = Icons.Outlined.GridView,
                    contentDescription = "Grid",
                    tint = TextGrey,
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardScreenPreview() {
    LockInTheme {
        DashboardScreen()
    }
}