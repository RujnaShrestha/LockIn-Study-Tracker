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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.CheckBox
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import android.content.Intent
import androidx.activity.viewModels
import com.example.lockinsoniya.viewmodel.StreakViewModel

private val StreakBg = Color(0xFFFBF1DC)
private val StreakInk = Color(0xFF3B2A2A)
private val StreakMuted = Color(0xFF7A6F6A)
private val StreakBorder = Color(0xFFE6E1D8)
private val StreakBlue = Color(0xFFC5DCE8)
private val StreakYellow = Color(0xFFFDEFB8)
private val StreakEmpty = Color(0xFFEBEAE6)

class StudyStreaks : ComponentActivity() {
    private val viewModel: StreakViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockInSoniyaTheme {
                StudyStreakScreen(
                    currentStreak = viewModel.currentStreak,
                    longestStreak = viewModel.streak.longest,
                    weekDone = viewModel.weekDone,
                    onBack = { finish() },
                    onTabSelected = { index ->
                        when (index) {
                            0 -> startActivity(Intent(this, todolist::class.java))
                            1 -> startActivity(Intent(this, StudyCalendar::class.java))
                            2 -> startActivity(Intent(this, todolist::class.java))
                            3 -> {}
                            4 -> startActivity(Intent(this, StudyStatistics::class.java))
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun StudyStreakScreen(
    currentStreak: Int = 12,
    longestStreak: Int = 21,
    weekDone: List<Boolean> = listOf(true, true, true, true, true, true, false),
    onBack: () -> Unit = {},
    onTabSelected: (Int) -> Unit = {}

) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(StreakBg)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = CircleShape,
                    color = Color.White,
                    border = BorderStroke(1.dp, StreakBorder),
                    modifier = Modifier.size(40.dp),
                    onClick = onBack
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = StreakInk,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                Spacer(Modifier.width(12.dp))
                Text("Study Streak", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = StreakInk)
            }

            Spacer(Modifier.height(18.dp))

            Surface(
                shape = RoundedCornerShape(28.dp),
                color = Color.White,
                border = BorderStroke(1.dp, StreakBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(vertical = 22.dp, horizontal = 18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(StreakYellow),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Outlined.LocalFireDepartment,
                            contentDescription = null,
                            tint = StreakInk,

                            modifier = Modifier.size(28.dp)
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    Text("$currentStreak", fontSize = 44.sp, fontWeight = FontWeight.ExtraBold, color = StreakInk)
                    Text("day streak", fontSize = 13.sp, color = StreakMuted)
                    Spacer(Modifier.height(18.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        listOf("M", "T", "W", "T", "F", "S", "S").forEachIndexed { i, label ->
                            DayDot(label, weekDone.getOrElse(i) { false })
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard("Current", "$currentStreak days", StreakBlue, Modifier.weight(1f))
                StatCard("Longest", "$longestStreak days", StreakYellow, Modifier.weight(1f))
            }

            Spacer(Modifier.height(12.dp))

            Surface(
                shape = RoundedCornerShape(20.dp),
                color = Color.White,
                border = BorderStroke(1.dp, StreakBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Outlined.Info,
                        contentDescription = null,
                        tint = StreakInk,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(10.dp))
                    Text(
                        "Miss a day and your current streak resets to 0 — your longest streak is always kept.",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = StreakInk,
                        lineHeight = 17.sp
                    )
                }
            }
        }

        BottomNavBar(
            selectedIndex = 3,
            selectedColor = StreakBlue,
            borderColor = StreakBorder,
            onTabSelected = onTabSelected,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 20.dp)
        )
    }
}

@Composable
private fun DayDot(label: String, done: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, fontSize = 11.sp, color = StreakInk, fontWeight = FontWeight.Medium)
        Spacer(Modifier.height(6.dp))
        Box(
            modifier = Modifier
                .size(26.dp)
                .clip(CircleShape)
                .background(if (done) StreakInk else StreakEmpty),
            contentAlignment = Alignment.Center
        ) {
            if (done) {
                Icon(
                    Icons.Filled.Check,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(14.dp)
                )
            }
        }
    }
}

@Composable
private fun StatCard(title: String, value: String, color: Color, modifier: Modifier = Modifier) {
    Surface(
        shape = RoundedCornerShape(22.dp),
        color = color,
        border = BorderStroke(1.dp, StreakBorder),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 18.dp)) {
            Text(title, fontSize = 12.sp, color = StreakMuted, fontWeight = FontWeight.Medium)
            Spacer(Modifier.height(4.dp))
            Text(value, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = StreakInk)
        }
    }
}

@Composable
fun BottomNavBar(
    selectedIndex: Int,
    modifier: Modifier = Modifier,
    selectedColor: Color = Color(0xFFC5DCE8),
    borderColor: Color? = null,
    onTabSelected: (Int) -> Unit = {}
) {
    val icons: List<ImageVector> = listOf(
        Icons.Outlined.Home,
        Icons.Outlined.Schedule,
        Icons.Outlined.CheckBox,
        Icons.Outlined.BarChart,
        Icons.Outlined.GridView
    )
    Surface(
        shape = RoundedCornerShape(50),
        color = Color.White,
        shadowElevation = if (borderColor == null) 10.dp else 0.dp,
        border = borderColor?.let { BorderStroke(1.dp, it) },
        modifier = modifier.padding(horizontal = 24.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            icons.forEachIndexed { i, icon ->
                val selected = i == selectedIndex
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(if (selected) selectedColor else Color.Transparent)
                        .clickable { onTabSelected(i) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        if (selected && i == 3 && borderColor != null) Icons.Filled.BarChart else icon,
                        contentDescription = null,
                        tint = StreakInk,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 760)
@Composable
fun StudyStreakPreview() {
    LockInSoniyaTheme {
        StudyStreakScreen()
    }
}
