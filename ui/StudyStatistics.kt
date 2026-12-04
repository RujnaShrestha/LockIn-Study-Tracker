package com.example.lockinsoniya

import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val StatsBg = Color(0xFFD0C9F5)
private val StatsInk = Color(0xFF111111)
private val StatsMuted = Color(0xFF8A8A99)
private val StatsYellow = Color(0xFFF9D76B)
private val StatsTrack = Color(0xFFEEEEF8)
private val StatsPoint = Color(0xFFF5B5D8)

data class SubjectHours(val name: String, val hours: Int, val color: Color)

@Composable
fun StatisticsScreen(
    totalStudy: String = "128h 40m",
    dailyAverage: String = "3h 12m",
    subjects: List<SubjectHours> = listOf(
        SubjectHours("Calculus", 38, Color(0xFFF2707D)),
        SubjectHours("Biology", 27, Color(0xFFA5B87A)),
        SubjectHours("History", 21, Color(0xFFB8C6F0))
    ),
    trend: List<Float> = listOf(0.2f, 0.42f, 0.35f, 0.6f, 0.55f, 0.78f, 0.72f, 0.92f),
    startLabel: String = "Sep",
    endLabel: String = "Oct"
) {
    val maxHours = (subjects.maxOfOrNull { it.hours } ?: 1).toFloat()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(StatsBg)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 16.dp)
        ) {
            Text("Statistics", fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, color = StatsInk)

            Spacer(Modifier.height(16.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatsTile("Total study", totalStudy, Color.White, Modifier.weight(1f))
                StatsTile("Daily average", dailyAverage, StatsYellow, Modifier.weight(1f))
            }

            Spacer(Modifier.height(12.dp))

            Surface(shape = RoundedCornerShape(28.dp), color = Color.White, modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Most productive subjects", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = StatsInk)
                    Spacer(Modifier.height(14.dp))
                    subjects.forEachIndexed { i, subject ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("${i + 1}", fontSize = 12.sp, color = StatsMuted, modifier = Modifier.width(18.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(subject.name, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = StatsInk)
                                Spacer(Modifier.height(4.dp))
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(8.dp)
                                        .clip(RoundedCornerShape(50))
                                        .background(StatsTrack)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth(subject.hours / maxHours * 0.85f)
                                            .height(8.dp)
                                            .clip(RoundedCornerShape(50))
                                            .background(subject.color)
                                    )
                                }
                            }
                            Spacer(Modifier.width(14.dp))
                            Text("${subject.hours}h", fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, color = StatsInk)
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            Surface(shape = RoundedCornerShape(28.dp), color = Color.White, modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        "Performance trend · last 8 weeks",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = StatsInk
                    )
                    Spacer(Modifier.height(16.dp))
                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(110.dp)
                    ) {
                        val r = 4.dp.toPx()
                        val stepX = (size.width - 2 * r) / (trend.size - 1)
                        val usableHeight = size.height - 2 * r
                        val points = trend.mapIndexed { i, v ->
                            Offset(r + stepX * i, size.height - r - v * usableHeight)
                        }
                        val path = Path().apply {
                            moveTo(points.first().x, points.first().y)
                            points.drop(1).forEach { lineTo(it.x, it.y) }
                        }
                        drawPath(
                            path,
                            StatsInk,
                            style = Stroke(width = 2.5.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
                        )
                        points.forEach {
                            drawCircle(StatsPoint, r, it)
                            drawCircle(StatsInk, r, it, style = Stroke(width = 1.5.dp.toPx()))
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(startLabel, fontSize = 11.sp, color = StatsMuted)
                        Text(endLabel, fontSize = 11.sp, color = StatsMuted)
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
private fun StatsTile(title: String, value: String, color: Color, modifier: Modifier = Modifier) {
    Surface(shape = RoundedCornerShape(24.dp), color = color, modifier = modifier) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) {
            Text(title, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = StatsInk)
            Spacer(Modifier.height(4.dp))
            Text(value, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = StatsInk)
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 760)
@Composable
fun StatisticsPreview() {
    StatisticsScreen()
}