package com.example.lockinsoniya.view

import android.widget.Toast
import androidx.activity.viewModels
import androidx.compose.runtime.LaunchedEffect
import com.example.lockinsoniya.model.StudySession
import com.example.lockinsoniya.viewmodel.SessionViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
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
import com.example.lockinsoniya.view.ui.theme.LockInSoniyaTheme

private val StatsBg = Color(0xFFFBF1DC)
private val StatsInk = Color(0xFF3B2A2A)
private val StatsMuted = Color(0xFF7A6F6A)
private val StatsBorder = Color(0xFFE6E1D8)
private val StatsYellow = Color(0xFFFDEFB8)
private val StatsTrack = Color(0xFFF3EFE6)
private val StatsPointPink = Color(0xFFF5B5D8)
private val StatsPointYellow = Color(0xFFFDEFB8)
private val StatsPointBlue = Color(0xFFC5DCE8)

class StudyStatistics : ComponentActivity() {
    private val viewModel: SessionViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockInSoniyaTheme {
                LaunchedEffect(viewModel.error) {
                    viewModel.error?.let { Toast.makeText(this@StudyStatistics, it, Toast.LENGTH_LONG).show() }
                }
                LiveStatistics(viewModel.sessions)
            }
        }
    }
}

// Turns saved sessions into the numbers shown on the screen
@Composable
private fun LiveStatistics(sessions: List<StudySession>) {
    val day = 86_400_000L
    val now = System.currentTimeMillis()
    fun minutes(list: List<StudySession>) = list.sumOf { (it.endTime - it.startTime) / 60000 }
    fun text(m: Long) = "${m / 60}h ${m % 60}m"

    val total = minutes(sessions)
    val days = sessions.minOfOrNull { it.startTime }?.let { (now - it) / day + 1 } ?: 1L
    val colors = listOf(StatsInk, Color(0xFFC5DCE8), StatsYellow)
    val top = sessions.groupBy { it.subjectName }
        .map { it.key to minutes(it.value) }
        .sortedByDescending { it.second }
        .take(3)
        .mapIndexed { i, (name, m) -> SubjectHours(name, ((m + 30) / 60).toInt(), colors[i]) }

    // Oldest week first, newest week last
    val weeks = (7 downTo 0).map { ago ->
        minutes(sessions.filter { (now - it.startTime) / (7 * day) == ago.toLong() })
    }
    val busiest = weeks.maxOf { it }.coerceAtLeast(1L)
    val month = SimpleDateFormat("MMM", Locale.ENGLISH)

    StatisticsScreen(
        totalStudy = text(total),
        dailyAverage = text(total / days),
        subjects = top,
        trend = weeks.map { it.toFloat() / busiest },
        startLabel = month.format(Date(now - 49 * day)),
        endLabel = month.format(Date(now))
    )
}

data class SubjectHours(val name: String, val hours: Int, val color: Color)

@Composable
fun StatisticsScreen(
    totalStudy: String = "128h 40m",
    dailyAverage: String = "3h 12m",
    subjects: List<SubjectHours> = listOf(
        SubjectHours("Calculus", 38, StatsInk),
        SubjectHours("Biology", 27, Color(0xFFC5DCE8)),
        SubjectHours("History", 21, StatsYellow)
    ),
    trend: List<Float> = listOf(0.2f, 0.42f, 0.35f, 0.6f, 0.55f, 0.78f, 0.72f, 0.92f),
    startLabel: String = "Sep",
    endLabel: String = "Oct",
    onTabSelected: (Int) -> Unit = {}
) {
    val maxHours = (subjects.maxOfOrNull { it.hours } ?: 1).coerceAtLeast(1).toFloat()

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

            Surface(
                shape = RoundedCornerShape(28.dp),
                color = Color.White,
                border = BorderStroke(1.dp, StatsBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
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
                            Text("${i + 1}. ${subject.name}", fontSize = 13.sp, fontWeight = FontWeight.Medium, color = StatsInk, modifier = Modifier.weight(1f))
                            Text("${subject.hours}h", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = StatsInk)
                        }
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
                                    .fillMaxWidth(subject.hours / maxHours * 0.95f)
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(50))
                                    .background(subject.color)
                            )
                        }
                        if (i < subjects.size - 1) {
                            Spacer(Modifier.height(10.dp))
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            Surface(
                shape = RoundedCornerShape(28.dp),
                color = Color.White,
                border = BorderStroke(1.dp, StatsBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        "Performance trend · last 8 weeks",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = StatsInk
                    )
                    Spacer(Modifier.height(16.dp))
                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(110.dp)
                    ) {
                        val r = 5.dp.toPx()
                        val stepX = (size.width - 2 * r) / (trend.size - 1)
                        val usableHeight = size.height - 2 * r
                        val points = trend.mapIndexed { idx, v ->
                            Offset(r + stepX * idx, size.height - r - v * usableHeight)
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
                        points.forEachIndexed { idx, pt ->
                            val circleColor = when (idx % 3) {
                                0 -> StatsPointYellow
                                1 -> StatsPointBlue
                                else -> StatsPointPink
                            }
                            drawCircle(Color.White, r + 1.dp.toPx(), pt)
                            drawCircle(circleColor, r, pt)
                            drawCircle(StatsInk, r, pt, style = Stroke(width = 1.5.dp.toPx()))
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(startLabel, fontSize = 11.sp, color = StatsMuted, fontWeight = FontWeight.Medium)
                        Text(endLabel, fontSize = 11.sp, color = StatsMuted, fontWeight = FontWeight.Medium)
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
private fun StatsTile(title: String, value: String, color: Color, modifier: Modifier = Modifier) {
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = color,
        border = BorderStroke(1.dp, StatsBorder),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 18.dp)) {
            Text(title, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = StatsMuted)
            Spacer(Modifier.height(6.dp))
            Text(value, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = StatsInk)
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 760)
@Composable
fun StatisticsPreview() {
    LockInSoniyaTheme {
        StatisticsScreen()
    }
}