package com.example.lockinsoniya

import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val ReportBg = Color(0xFFFBF1DC)
private val ReportInk = Color(0xFF111111)
private val ReportMuted = Color(0xFF8A8A99)
private val ReportBar = Color(0xFFD4CCF5)
private val ReportMint = Color(0xFFADE3D8)
private val ReportChip = Color(0xFFEEEEF8)

data class SubjectShare(val name: String, val percent: Int, val color: Color)

@Composable
fun WeeklyReportScreen(
    dateRange: String = "26 Oct – 1 Nov",
    totalHours: String = "17h 40m",
    change: String = "+12% vs last week",
    dayValues: List<Float> = listOf(0.52f, 0.75f, 0.32f, 1f, 0.64f, 0.1f, 0.58f),
    highlightIndex: Int = 3,
    subjects: List<SubjectShare> = listOf(
        SubjectShare("Calculus", 38, Color(0xFFF2707D)),
        SubjectShare("Biology", 26, Color(0xFFA5B87A)),
        SubjectShare("History", 20, Color(0xFFB8C6F0)),
        SubjectShare("Literature", 16, Color(0xFFF5B5D8))
    )
) {
    val dayLabels = listOf("M", "T", "W", "T", "F", "S", "S")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ReportBg)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 16.dp)
        ) {
            Text("Weekly Report", fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, color = ReportInk)

            Spacer(Modifier.height(16.dp))

            Surface(shape = RoundedCornerShape(50), color = Color.White, modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.padding(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    ArrowCircle(isLeft = true)
                    Text(dateRange, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = ReportInk)
                    ArrowCircle(isLeft = false)
                }
            }

            Spacer(Modifier.height(12.dp))

            Surface(shape = RoundedCornerShape(28.dp), color = Color.White, modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text("Hours per day", fontSize = 12.sp, color = ReportMuted)
                            Text(totalHours, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, color = ReportInk)
                        }
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(ReportMint)
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(change, fontSize = 11.sp, fontWeight = FontWeight.Medium, color = ReportInk)
                        }
                    }

                    Spacer(Modifier.height(16.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp),
                        verticalAlignment = Alignment.Bottom,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        dayValues.forEachIndexed { i, value ->
                            Box(
                                modifier = Modifier
                                    .width(32.dp)
                                    .height((120 * value).dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(if (i == highlightIndex) ReportInk else ReportBar)
                            )
                        }
                    }

                    Spacer(Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        dayLabels.forEach {
                            Text(
                                it,
                                modifier = Modifier.width(32.dp),
                                textAlign = TextAlign.Center,
                                fontSize = 11.sp,
                                color = ReportMuted
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            Surface(shape = RoundedCornerShape(28.dp), color = Color.White, modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Time by subject", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = ReportInk)

                    Spacer(Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        subjects.forEach {
                            Box(
                                modifier = Modifier
                                    .weight(it.percent.toFloat())
                                    .height(14.dp)
                                    .clip(RoundedCornerShape(50))
                                    .background(it.color)
                            )
                        }
                    }

                    Spacer(Modifier.height(14.dp))

                    subjects.forEach {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .clip(CircleShape)
                                    .background(it.color)
                            )
                            Spacer(Modifier.width(10.dp))
                            Text(
                                it.name,
                                modifier = Modifier.weight(1f),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                color = ReportInk
                            )
                            Text("${it.percent}%", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = ReportInk)
                        }
                    }
                }
            }
        }

        BottomNavBar(
            selectedIndex = 3,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 24.dp)
        )
    }
}

@Composable
private fun ArrowCircle(isLeft: Boolean) {
    Box(
        modifier = Modifier
            .size(32.dp)
            .clip(CircleShape)
            .background(ReportChip),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            if (isLeft) Icons.Filled.ChevronLeft else Icons.Filled.ChevronRight,
            contentDescription = if (isLeft) "Previous week" else "Next week",
            tint = ReportInk,
            modifier = Modifier.size(18.dp)
        )
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 760)
@Composable
fun WeeklyReportPreview() {
    WeeklyReportScreen()
}