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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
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

class PomodoroActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockInTheme {
                PomodoroScreen()
            }
        }
    }
}

@Composable
fun PomodoroScreen(
    modifier: Modifier = Modifier
) {
    val lavenderBackgroundColor = Color(0xFFDDD6FE)
    val darkColor = Color(0xFF141414)

    var selectedMode by remember { mutableIntStateOf(1) } // 0: Study timer, 1: Pomodoro
    var studyMinutes by remember { mutableIntStateOf(25) }
    var shortBreakMinutes by remember { mutableIntStateOf(5) }
    var longBreakMinutes by remember { mutableIntStateOf(15) }
    var isPaused by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(lavenderBackgroundColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(top = 16.dp, bottom = 110.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(18.dp)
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
            PomodoroModeSelector(
                selectedMode = selectedMode,
                onModeSelected = { selectedMode = it },
                darkColor = darkColor
            )

            // Round Badge (Focus · Round 2 of 4)
            Surface(
                shape = CircleShape,
                color = Color.White,
                modifier = Modifier.padding(vertical = 2.dp)
            ) {
                Text(
                    text = "Focus · Round 2 of 4",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = darkColor,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                )
            }

            // Main Circular Timer Display
            PomodoroTimerCircle(
                timeText = "15:00",
                subtitleText = "until break",
                darkColor = darkColor
            )

            // Custom Intervals Card
            Surface(
                shape = RoundedCornerShape(28.dp),
                color = Color.White,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Custom intervals",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = darkColor
                    )

                    // Interval Row 1: Study
                    IntervalSettingRow(
                        badgeColor = Color(0xFFFFC72C), // Yellow
                        label = "Study",
                        minutes = studyMinutes,
                        onDecrement = { if (studyMinutes > 1) studyMinutes-- },
                        onIncrement = { studyMinutes++ },
                        darkColor = darkColor
                    )

                    // Interval Row 2: Short break
                    IntervalSettingRow(
                        badgeColor = Color(0xFF76D7C4), // Teal/Mint
                        label = "Short break",
                        minutes = shortBreakMinutes,
                        onDecrement = { if (shortBreakMinutes > 1) shortBreakMinutes-- },
                        onIncrement = { shortBreakMinutes++ },
                        darkColor = darkColor
                    )

                    // Interval Row 3: Long break
                    IntervalSettingRow(
                        badgeColor = Color(0xFFFF9EAA), // Soft Pink
                        label = "Long break",
                        minutes = longBreakMinutes,
                        onDecrement = { if (longBreakMinutes > 1) longBreakMinutes-- },
                        onIncrement = { longBreakMinutes++ },
                        darkColor = darkColor
                    )
                }
            }

            // Main Action Button (Pause / Play)
            Surface(
                onClick = { isPaused = !isPaused },
                shape = CircleShape,
                color = darkColor,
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
                        imageVector = if (isPaused) Icons.Filled.PlayArrow else Icons.Filled.Pause,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isPaused) "Resume" else "Pause",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Floating Bottom Navigation Bar (Timer tab active)
        PomodoroFloatingBottomNavigation(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 24.dp)
        )
    }
}

@Composable
private fun PomodoroModeSelector(
    selectedMode: Int,
    onModeSelected: (Int) -> Unit,
    darkColor: Color
) {
    Surface(
        shape = CircleShape,
        color = Color.White,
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
private fun PomodoroTimerCircle(
    timeText: String,
    subtitleText: String,
    darkColor: Color
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.size(260.dp)
    ) {
        // Inner White Background Circle
        Surface(
            shape = CircleShape,
            color = Color.White,
            modifier = Modifier.size(230.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                Text(
                    text = timeText,
                    fontSize = 42.sp,
                    fontWeight = FontWeight.Bold,
                    color = darkColor
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitleText,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF79747E)
                )
            }
        }

        // Circular Outer Arc Progress Ring (Black arc around top & right)
        Canvas(modifier = Modifier.size(244.dp)) {
            val strokeWidth = 14.dp.toPx()
            // Track arc
            drawArc(
                color = Color.White.copy(alpha = 0.5f),
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(width = strokeWidth)
            )
            // Progress arc
            drawArc(
                color = darkColor,
                startAngle = -45f,
                sweepAngle = 220f,
                useCenter = false,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )
        }
    }
}

@Composable
private fun IntervalSettingRow(
    badgeColor: Color,
    label: String,
    minutes: Int,
    onDecrement: () -> Unit,
    onIncrement: () -> Unit,
    darkColor: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Left side: Colored dot + Label
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .clip(CircleShape)
                    .background(badgeColor)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = label,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = darkColor
            )
        }

        // Right side: - Button, Duration text, + Button
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Minus Button
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFF0EFF5))
                    .clickable { onDecrement() },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "–",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = darkColor
                )
            }

            // Duration
            Text(
                text = "$minutes min",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = darkColor
            )

            // Plus Button
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(darkColor)
                    .clickable { onIncrement() },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "+",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
private fun PomodoroFloatingBottomNavigation(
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
            // Home tab
            IconButton(onClick = { /* Home */ }) {
                Icon(
                    imageVector = Icons.Outlined.Home,
                    contentDescription = "Home",
                    tint = Color(0xFF79747E),
                    modifier = Modifier.size(22.dp)
                )
            }

            // Selected Timer tab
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
fun PomodoroScreenPreview() {
    LockInTheme {
        PomodoroScreen()
    }
}
