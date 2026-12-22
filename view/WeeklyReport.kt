package com.example.lockinkashyabi.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lockinkashyabi.ui.theme.LockInColors

private data class DayHours(val label: String, val hours: Float)
private data class SubjectShare(val name: String, val percent: Int, val color: androidx.compose.ui.graphics.Color)

@Composable
fun WeeklyReportScreen(
    onPreviousWeek: () -> Unit = {},
    onNextWeek: () -> Unit = {}
) {
    val days = listOf(
        DayHours("M", 2.4f), DayHours("T", 3.0f), DayHours("W", 2.2f), DayHours("T", 4.2f),
        DayHours("F", 2.0f), DayHours("S", 2.3f), DayHours("S", 1.5f)
    )
    val subjects = listOf(
        SubjectShare("Calculus", 38, LockInColors.Brown),
        SubjectShare("Biology", 26, LockInColors.Blue),
        SubjectShare("History", 20, LockInColors.Yellow),
        SubjectShare("Literature", 16, LockInColors.Border)
    )
    val maxHours = days.maxOf { it.hours }

    Column(
        Modifier.fillMaxSize().background(LockInColors.Background).statusBarsPadding().navigationBarsPadding()
    ) {
        ScreenHeader("Weekly Report")
        Column(
            Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Week selector
            LockInCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onPreviousWeek, modifier = Modifier.size(28.dp)) {
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, "Previous week", tint = LockInColors.Brown)
                    }
                    Text(
                        "26 Oct – 1 Nov",
                        modifier = Modifier.weight(1f),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = LockInColors.Brown
                    )
                    IconButton(onClick = onNextWeek, modifier = Modifier.size(28.dp)) {
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, "Next week", tint = LockInColors.Brown)
                    }
                }
            }

            // Hours per day
            LockInCard {
                Row(verticalAlignment = Alignment.Top) {
                    Column(Modifier.weight(1f)) {
                        Text("Hours per day", fontSize = 11.sp, color = LockInColors.Muted)
                        Text("17h 40m", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = LockInColors.Brown)
                    }
                    Pill("+12% vs last week", LockInColors.Yellow)
                }
                Spacer(Modifier.height(16.dp))
                Row(
                    Modifier.fillMaxWidth().height(130.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    days.forEach { d ->
                        val highest = d.hours == maxHours
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                Modifier
                                    .width(26.dp)
                                    .height((100 * d.hours / maxHours).dp)
                                    .background(
                                        if (highest) LockInColors.Brown else LockInColors.Blue,
                                        RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp)
                                    )
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(d.label, fontSize = 10.sp, color = LockInColors.Muted)
                        }
                    }
                }
            }

            // Time by subject
            LockInCard {
                Text("Time by subject", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = LockInColors.Brown)
                Spacer(Modifier.height(12.dp))
                Row(Modifier.fillMaxWidth().height(10.dp).background(LockInColors.Border, RoundedCornerShape(50))) {
                    subjects.forEach { s ->
                        Box(Modifier.weight(s.percent.toFloat()).fillMaxHeight().background(s.color))
                    }
                }
                Spacer(Modifier.height(12.dp))
                subjects.forEach { s ->
                    Row(Modifier.padding(vertical = 3.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(8.dp).background(s.color, CircleShape))
                        Spacer(Modifier.width(8.dp))
                        Text(s.name, fontSize = 12.sp, color = LockInColors.Brown, modifier = Modifier.weight(1f))
                        Text("${s.percent}%", fontSize = 12.sp, color = LockInColors.Muted)
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun WeeklyReportPreview() {
    MaterialTheme {
        WeeklyReportScreen()
    }
}
