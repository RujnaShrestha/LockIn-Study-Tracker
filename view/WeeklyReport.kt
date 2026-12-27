package com.example.lockinkashyabi.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lockinkashyabi.ui.theme.LockInColors

private data class DayBar(val label: String, val heightDp: Int, val color: Color)
private data class SubjectShare(val name: String, val percent: Int, val color: Color)

@Composable
fun WeeklyReportScreen(
    onPreviousWeek: () -> Unit = {},
    onNextWeek: () -> Unit = {},
    onSelectTab: (Int) -> Unit = {}
) {
    val bars = listOf(
        DayBar("M", 55, LockInColors.Blue),
        DayBar("T", 85, LockInColors.Blue),
        DayBar("W", 40, LockInColors.Blue),
        DayBar("T", 115, LockInColors.Brown),
        DayBar("F", 75, LockInColors.Blue),
        DayBar("S", 22, LockInColors.Yellow),
        DayBar("S", 55, LockInColors.Blue)
    )

    val subjects = listOf(
        SubjectShare("Calculus", 38, LockInColors.Brown),
        SubjectShare("Biology", 26, LockInColors.Blue),
        SubjectShare("History", 20, LockInColors.Yellow),
        SubjectShare("Literature", 16, LockInColors.Border)
    )

    Column(
        Modifier
            .fillMaxSize()
            .background(LockInColors.Background)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // Top Header Title (large bold text, no back arrow)
        Text(
            text = "Weekly Report",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = LockInColors.Brown,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)
        )

        Column(
            Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Week Selector Pill Card
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(50),
                color = LockInColors.Card,
                border = BorderStroke(1.dp, LockInColors.Border)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .clickable(onClick = onPreviousWeek),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                            contentDescription = "Previous week",
                            tint = LockInColors.Brown,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Text(
                        text = "26 Oct – 1 Nov",
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.Center,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = LockInColors.Brown
                    )
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .clickable(onClick = onNextWeek),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = "Next week",
                            tint = LockInColors.Brown,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            // Card 1: Hours per day & Bar Chart
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = LockInColors.Card),
                border = BorderStroke(1.dp, LockInColors.Border),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Column(Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column {
                            Text(
                                "Hours per day",
                                fontSize = 12.sp,
                                color = LockInColors.Muted
                            )
                            Spacer(Modifier.height(2.dp))
                            Text(
                                "17h 40m",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = LockInColors.Brown
                            )
                        }
                        Box(
                            modifier = Modifier
                                .background(LockInColors.Yellow, RoundedCornerShape(50))
                                .padding(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                            Text(
                                "+12% vs last week",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = LockInColors.Brown
                            )
                        }
                    }

                    Spacer(Modifier.height(24.dp))

                    // Bar Chart
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(130.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        bars.forEach { bar ->
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Bottom,
                                modifier = Modifier.fillMaxHeight()
                            ) {
                                Box(
                                    modifier = Modifier
                                        .width(26.dp)
                                        .height(bar.heightDp.dp)
                                        .background(bar.color, RoundedCornerShape(50))
                                )
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    bar.label,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = LockInColors.Brown
                                )
                            }
                        }
                    }
                }
            }

            // Card 2: Time by subject
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = LockInColors.Card),
                border = BorderStroke(1.dp, LockInColors.Border),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Column(Modifier.padding(18.dp)) {
                    Text(
                        "Time by subject",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = LockInColors.Brown
                    )

                    Spacer(Modifier.height(14.dp))

                    // Segmented Ratio Bar
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(12.dp)
                    ) {
                        subjects.forEachIndexed { index, s ->
                            Box(
                                modifier = Modifier
                                    .weight(s.percent.toFloat())
                                    .fillMaxHeight()
                                    .background(s.color, RoundedCornerShape(50))
                            )
                            if (index < subjects.lastIndex) {
                                Spacer(Modifier.width(4.dp))
                            }
                        }
                    }

                    Spacer(Modifier.height(16.dp))

                    // Breakdown List
                    subjects.forEach { s ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .background(s.color, CircleShape)
                            )
                            Spacer(Modifier.width(10.dp))
                            Text(
                                s.name,
                                fontSize = 13.sp,
                                color = LockInColors.Brown,
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                "${s.percent}%",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = LockInColors.Brown
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(8.dp))
        }

        // Bottom Navigation Bar with Bar Chart selected (index 3)
        LockInBottomBar(selectedIndex = 3, onSelectIndex = onSelectTab)
    }
}

@Preview(showBackground = true)
@Composable
private fun WeeklyReportPreview() {
    MaterialTheme {
        WeeklyReportScreen()
    }
}
