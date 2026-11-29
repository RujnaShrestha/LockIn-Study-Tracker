package com.example.lockin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.TaskAlt
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.example.lockin.ui.theme.LockInTheme

class StudyTimerActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockInTheme {
                StudyTimerScreen()
            }
        }
    }
}

@Composable
fun StudyTimerScreen(
    modifier: Modifier = Modifier
) {
    val yellowBackgroundColor = Color(0xFFF7D560)
    val creamCardColor = Color(0xFFFFF7DF)
    val darkColor = Color(0xFF141414)

    var selectedMode by remember { mutableIntStateOf(0) } // 0: Study timer, 1: Pomodoro
    var selectedSubjectIndex by remember { mutableIntStateOf(0) }
    var isRunning by remember { mutableStateOf(true) }

    val subjects = listOf("Calculus", "Biology", "History", "+ Add")

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(yellowBackgroundColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(top = 16.dp, bottom = 110.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {
            // Header Title
            Text(
                text = "Study Timer",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = darkColor,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            )

            // Segmented Mode Switcher (Study timer / Pomodoro)
            ModeSelector(
                selectedMode = selectedMode,
                onModeSelected = { selectedMode = it },
                creamColor = creamCardColor,
                darkColor = darkColor
            )

            // Subject Selector Tags
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                subjects.forEachIndexed { index, subject ->
                    SubjectTag(
                        text = subject,
                        isSelected = (index == selectedSubjectIndex),
                        onClick = {
                            if (index < subjects.size - 1) {
                                selectedSubjectIndex = index
                            } else {
                                // TODO: Add subject action
                            }
                        },
                        creamColor = creamCardColor,
                        darkColor = darkColor
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Main Circular Timer Display
            TimerDisplayCircle(
                timeText = "00:42:15",
                subjectName = subjects.getOrNull(selectedSubjectIndex) ?: "Calculus",
                isRunning = isRunning,
                creamColor = creamCardColor,
                darkColor = darkColor
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Controls (Pause & Stop Buttons)
            Row(
                horizontalArrangement = Arrangement.spacedBy(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Pause / Resume Button
                Surface(
                    onClick = { isRunning = !isRunning },
                    shape = CircleShape,
                    color = darkColor,
                    modifier = Modifier.size(64.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Pause,
                            contentDescription = if (isRunning) "Pause" else "Resume",
                            tint = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                // Stop Button
                Surface(
                    onClick = { isRunning = false },
                    shape = CircleShape,
                    color = Color(0xFFFA7373), // Coral pink/red
                    modifier = Modifier.size(64.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Stop,
                            contentDescription = "Stop",
                            tint = darkColor,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Information Card
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = creamCardColor,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Schedule,
                        contentDescription = null,
                        tint = darkColor,
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = "Paused time isn't counted. Stopping saves the session with subject, date and duration.",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF383428),
                        lineHeight = 16.sp
                    )
                }
            }
        }

        // Floating Bottom Navigation Bar (Timer tab active)
        TimerFloatingBottomNavigation(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 24.dp)
        )
    }
}

@Composable
private fun ModeSelector(
    selectedMode: Int,
    onModeSelected: (Int) -> Unit,
    creamColor: Color,
    darkColor: Color
) {
    Surface(
        shape = CircleShape,
        color = creamColor,
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Option 0: Study timer
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize()
                    .clip(CircleShape)
                    .background(if (selectedMode == 0) darkColor else Color.Transparent)
                    .clickable { onModeSelected(0) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Study timer",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (selectedMode == 0) Color.White else darkColor
                )
            }

            // Option 1: Pomodoro
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize()
                    .clip(CircleShape)
                    .background(if (selectedMode == 1) darkColor else Color.Transparent)
                    .clickable { onModeSelected(1) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Pomodoro",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (selectedMode == 1) Color.White else darkColor
                )
            }
        }
    }
}

@Composable
private fun SubjectTag(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    creamColor: Color,
    darkColor: Color
) {
    Box(
        modifier = Modifier
            .clip(CircleShape)
            .background(if (isSelected) darkColor else creamColor)
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (isSelected) Color.White else darkColor
        )
    }
}

@Composable
private fun TimerDisplayCircle(
    timeText: String,
    subjectName: String,
    isRunning: Boolean,
    creamColor: Color,
    darkColor: Color
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.size(270.dp)
    ) {
        // Cream Background Circle
        Surface(
            shape = CircleShape,
            color = creamColor,
            modifier = Modifier.size(240.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                Text(
                    text = if (isRunning) "Running" else "Paused",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF757062)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = timeText,
                    fontSize = 38.sp,
                    fontWeight = FontWeight.Bold,
                    color = darkColor
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = subjectName,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = darkColor
                )
            }
        }

        // Circular Outer Arc Progress Ring (Black thick ring along top-right)
        Canvas(modifier = Modifier.size(254.dp)) {
            val strokeWidth = 14.dp.toPx()
            drawArc(
                color = darkColor,
                startAngle = -90f,
                sweepAngle = 140f,
                useCenter = false,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )
        }
    }
}

@Composable
private fun TimerFloatingBottomNavigation(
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
            // Home tab (Unselected)
            IconButton(onClick = { /* Home */ }) {
                Icon(
                    imageVector = Icons.Outlined.Home,
                    contentDescription = "Home",
                    tint = Color(0xFF79747E),
                    modifier = Modifier.size(22.dp)
                )
            }

            // Selected Timer tab (Lavender circle background)
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFDDD6FE)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.Schedule,
                    contentDescription = "Timer",
                    tint = Color(0xFF1C1B1F),
                    modifier = Modifier.size(22.dp)
                )
            }

            // Tasks tab
            IconButton(onClick = { /* Tasks */ }) {
                Icon(
                    imageVector = Icons.Outlined.TaskAlt,
                    contentDescription = "Tasks",
                    tint = Color(0xFF79747E),
                    modifier = Modifier.size(22.dp)
                )
            }

            // Analytics tab
            IconButton(onClick = { /* Analytics */ }) {
                Icon(
                    imageVector = Icons.Outlined.BarChart,
                    contentDescription = "Analytics",
                    tint = Color(0xFF79747E),
                    modifier = Modifier.size(22.dp)
                )
            }

            // Grid tab
            IconButton(onClick = { /* Grid */ }) {
                Icon(
                    imageVector = Icons.Outlined.GridView,
                    contentDescription = "Grid",
                    tint = Color(0xFF79747E),
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StudyTimerScreenPreview() {
    LockInTheme {
        StudyTimerScreen()
    }
}
