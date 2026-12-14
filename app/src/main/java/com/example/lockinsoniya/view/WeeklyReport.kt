package com.example.lockinsoniya.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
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
import com.example.lockinsoniya.view.ui.theme.LockInSoniyaTheme

private val ReportBg = Color(0xFFFBF1DC)
private val ReportInk = Color(0xFF3B2A2A)
private val ReportMuted = Color(0xFF7A6F6A)
private val ReportBorder = Color(0xFFE6E1D8)
private val ReportBar = Color(0xFFC5DCE8)
private val ReportYellow = Color(0xFFFDEFB8)
private val ReportChip = Color(0xFFF3EFE6)

class WeeklyReport : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockInSoniyaTheme {
                WeeklyReportScreen()
            }
        }
    }
}

data class SubjectShare(val name: String, val percent: Int, val color: Color)

@Composable
fun WeeklyReportScreen(
    dateRange: String = "26 Oct – 1 Nov",
    totalHours: String = "17h 40m",
    change: String = "+12% vs last week",
    dayValues: List<Float> = listOf(0.52f, 0.75f, 0.32f, 1f, 0.64f, 0.15f, 0.58f),
    dayColors: List<Color> = listOf(ReportBar, ReportBar, ReportBar, ReportInk, ReportBar, ReportYellow, ReportBar),
    highlightIndex: Int = 3,
    subjects: List<SubjectShare> = listOf(
        SubjectShare("Calculus", 38, ReportInk),
        SubjectShare("Biology", 26, ReportBar),
        SubjectShare("History", 20, ReportYellow),
        SubjectShare("Literature", 16, Color(0xFFEBEAE6))
    ),
    onTabSelected: (Int) -> Unit = {}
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

            Surface(
                shape = RoundedCornerShape(50),
                color = Color.White,
                border = BorderStroke(1.dp, ReportBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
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

            Surface(
                shape = RoundedCornerShape(28.dp),
                color = Color.White,
                border = BorderStroke(1.dp, ReportBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text("Hours per day", fontSize = 12.sp, color = ReportMuted, fontWeight = FontWeight.Medium)
                            Spacer(Modifier.height(4.dp))
                            Text(totalHours, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, color = ReportInk)
                        }
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = ReportYellow
                        ) {
                            Box(modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)) {
                                Text(change, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = ReportInk)
                            }
                        }
                    }

                    Spacer(Modifier.height(20.dp))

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
                                    .height((120 * value).coerceAtLeast(16f).dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(dayColors.getOrElse(i) { ReportBar })
                            )
                        }
                    }

                    Spacer(Modifier.height(10.dp))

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
                                fontWeight = FontWeight.Medium,
                                color = ReportMuted
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            Surface(
                shape = RoundedCornerShape(28.dp),
                color = Color.White,
                border = BorderStroke(1.dp, ReportBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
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

                    Spacer(Modifier.height(16.dp))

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
            onTabSelected = onTabSelected,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 24.dp)
        )
    }
}

@Composable
private fun ArrowCircle(isLeft: Boolean) {
    Surface(
        shape = CircleShape,
        color = ReportChip,
        modifier = Modifier.size(32.dp)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                if (isLeft) Icons.Filled.ChevronLeft else Icons.Filled.ChevronRight,
                contentDescription = null,
                tint = ReportInk,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 760)
@Composable
fun WeeklyReportPreview() {
    LockInSoniyaTheme {
        WeeklyReportScreen()
    }
}
