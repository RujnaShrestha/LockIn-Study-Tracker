package com.example.lockinsoniya.view

import android.widget.Toast
import androidx.activity.viewModels
import androidx.compose.runtime.LaunchedEffect
import com.example.lockinsoniya.model.StudySession
import com.example.lockinsoniya.viewmodel.SessionViewModel
import java.util.Date
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.GregorianCalendar
import java.util.Locale

private val CalendarBg = Color(0xFFFAF9F4)
private val CalendarDark = Color(0xFF453030)
private val CalendarText = Color(0xFF2B1D1D)
private val CalendarMuted = Color(0xFF6F5F5F)
private val CalendarBorder = Color(0xFFE8E2DE)
private val CalendarYellow = Color(0xFFFFEFB8)
private val CalendarBlue = Color(0xFFC9DEEB)

private enum class CalendarNavIcon { HOME, CLOCK, CHECK, CHART, GRID }

@Composable
fun StudyCalendarScreen(
    sessions: List<StudySession> = emptyList(),
    completedTasks: List<Pair<Long, String>> = emptyList(),
    onNavigate: (Int) -> Unit = {}
) {
    val today = Calendar.getInstance()
    // Month is zero-based: 9 = October
    var year by rememberSaveable { mutableIntStateOf(today.get(Calendar.YEAR)) }
    var month by rememberSaveable { mutableIntStateOf(today.get(Calendar.MONTH)) }
    var selectedDay by rememberSaveable { mutableIntStateOf(today.get(Calendar.DAY_OF_MONTH)) }

    fun changeMonth(step: Int) {
        val date = GregorianCalendar(year, month, 1)
        date.add(Calendar.MONTH, step)
        year = date.get(Calendar.YEAR)
        month = date.get(Calendar.MONTH)
        selectedDay = 1
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CalendarBg)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 12.dp)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(top = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                "Study Calendar",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = CalendarText
            )

            CalendarMonthCard(
                year = year,
                month = month,
                selectedDay = selectedDay,
                onPrevious = { changeMonth(-1) },
                onNext = { changeMonth(1) },
                onDayClick = { selectedDay = it }
            )
            CalendarDayCard(year, month, selectedDay, sessions, completedTasks)
        }

        CalendarBottomBar(onNavigate)
    }
}

@Composable
private fun CalendarMonthCard(
    year: Int,
    month: Int,
    selectedDay: Int,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onDayClick: (Int) -> Unit
) {
    val firstDay = GregorianCalendar(year, month, 1)
    val offset = firstDay.get(Calendar.DAY_OF_WEEK) - 1
    val totalDays = firstDay.getActualMaximum(Calendar.DAY_OF_MONTH)
    val title = SimpleDateFormat("MMMM yyyy", Locale.ENGLISH).format(firstDay.time)
    val cells = List(offset) { 0 } + (1..totalDays).toList()

    CalendarCard {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CalendarArrow("‹", "Previous month", onPrevious)
            Text(
                title,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = CalendarText
            )
            CalendarArrow("›", "Next month", onNext)
        }

        Spacer(Modifier.height(8.dp))

        Row {
            listOf("S", "M", "T", "W", "T", "F", "S").forEach {
                Text(
                    it,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    fontSize = 11.sp,
                    color = CalendarMuted
                )
            }
        }

        Spacer(Modifier.height(6.dp))

        cells.chunked(7).forEach { week ->
            Row {
                for (index in 0 until 7) {
                    val day = week.getOrElse(index) { 0 }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        if (day != 0) {
                            val selected = day == selectedDay
                            Box(
                                modifier = Modifier
                                    .size(30.dp)
                                    .clip(CircleShape)
                                    .background(if (selected) CalendarDark else Color.Transparent)
                                    .clickable { onDayClick(day) },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    day.toString(),
                                    fontSize = 12.sp,
                                    color = if (selected) Color.White else CalendarText
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CalendarArrow(symbol: String, label: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(32.dp)
            .clip(CircleShape)
            .clickable(onClickLabel = label, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(symbol, fontSize = 22.sp, color = CalendarText)
    }
}

@Composable
private fun CalendarDayCard(
    year: Int,
    month: Int,
    day: Int,
    sessions: List<StudySession>,
    completedTasks: List<Pair<Long, String>>
) {
    val date = GregorianCalendar(year, month, day)
    val key = SimpleDateFormat("yyyyMMdd", Locale.ENGLISH)
    val selected = key.format(date.time)
    val title = SimpleDateFormat("EEE d MMM", Locale.ENGLISH).format(date.time)
    val time = SimpleDateFormat("HH:mm", Locale.ENGLISH)
    val daySessions = sessions.filter { key.format(Date(it.startTime)) == selected }
    val dayTasks = completedTasks.filter { key.format(Date(it.first)) == selected }
    val minutes = daySessions.sumOf { (it.endTime - it.startTime) / 60000 }

    CalendarCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = CalendarText)
                if (daySessions.isEmpty()) {
                    Text("No study sessions", fontSize = 11.sp, color = CalendarMuted)
                }
                daySessions.forEach {
                    Text(
                        "${it.subjectName} session · ${time.format(Date(it.startTime))} – ${time.format(Date(it.endTime))}",
                        fontSize = 11.sp,
                        color = CalendarMuted
                    )
                }
            }
            if (daySessions.isNotEmpty()) {
                val length = if (minutes % 60 == 0L) "${minutes / 60}h" else "${minutes / 60}h ${minutes % 60}m"
                Text(
                    length,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = CalendarText,
                    modifier = Modifier
                        .background(CalendarYellow, RoundedCornerShape(50))
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                )
            }
        }

        if (dayTasks.isNotEmpty()) {
            Spacer(Modifier.height(10.dp))
            Text("Completed tasks", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = CalendarText)
            dayTasks.forEach { CalendarTask(it.second) }
        }
    }
}

@Composable
private fun CalendarTask(name: String) {
    Row(
        modifier = Modifier.padding(top = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Canvas(modifier = Modifier.size(12.dp)) {
            val width = 1.5.dp.toPx()
            drawCircle(CalendarText, size.width / 2 - width / 2, style = Stroke(width))
            drawLine(
                CalendarText,
                Offset(size.width * 0.28f, size.height * 0.52f),
                Offset(size.width * 0.44f, size.height * 0.67f),
                width,
                StrokeCap.Round
            )
            drawLine(
                CalendarText,
                Offset(size.width * 0.44f, size.height * 0.67f),
                Offset(size.width * 0.72f, size.height * 0.36f),
                width,
                StrokeCap.Round
            )
        }
        Spacer(Modifier.width(8.dp))
        Text(name, fontSize = 11.sp, color = CalendarText)
    }
}

@Composable
private fun CalendarCard(content: @Composable ColumnScope.() -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        border = BorderStroke(1.dp, CalendarBorder)
    ) {
        Column(modifier = Modifier.padding(12.dp), content = content)
    }
}

@Composable
private fun CalendarBottomBar(onNavigate: (Int) -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(50),
        color = Color.White,
        border = BorderStroke(1.dp, CalendarBorder)
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            CalendarNavIcon.entries.forEachIndexed { index, icon ->
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(
                            if (icon == CalendarNavIcon.CHART) CalendarBlue else Color.Transparent
                        )
                        .clickable(onClickLabel = icon.name) { onNavigate(index) },
                    contentAlignment = Alignment.Center
                ) {
                    CalendarGlyph(icon)
                }
            }
        }
    }
}

@Composable
private fun CalendarGlyph(icon: CalendarNavIcon) {
    Canvas(modifier = Modifier.size(18.dp)) {
        scale(size.width / 24f, pivot = Offset.Zero) {
            val color = CalendarText
            val line = Stroke(width = 2f, cap = StrokeCap.Round, join = StrokeJoin.Round)

            fun segment(x1: Float, y1: Float, x2: Float, y2: Float) =
                drawLine(color, Offset(x1, y1), Offset(x2, y2), 2f, StrokeCap.Round)

            fun box(x: Float, y: Float, w: Float, h: Float) =
                drawRoundRect(color, Offset(x, y), Size(w, h), CornerRadius(1.5f), line)

            when (icon) {
                CalendarNavIcon.HOME -> {
                    val home = Path().apply {
                        moveTo(4f, 10f)
                        lineTo(12f, 3f)
                        lineTo(20f, 10f)
                        lineTo(20f, 21f)
                        lineTo(4f, 21f)
                        close()
                    }
                    drawPath(home, color, style = line)
                    box(10f, 14f, 4f, 7f)
                }
                CalendarNavIcon.CLOCK -> {
                    drawCircle(color, 9f, Offset(12f, 12f), style = line)
                    segment(12f, 7f, 12f, 12f)
                    segment(12f, 12f, 15f, 14f)
                }
                CalendarNavIcon.CHECK -> {
                    box(4f, 4f, 16f, 16f)
                    segment(8f, 12f, 11f, 15f)
                    segment(11f, 15f, 16f, 9f)
                }
                CalendarNavIcon.CHART -> {
                    segment(6f, 12f, 6f, 20f)
                    segment(12f, 4f, 12f, 20f)
                    segment(18f, 9f, 18f, 20f)
                }
                CalendarNavIcon.GRID -> {
                    box(4f, 4f, 6f, 6f)
                    box(14f, 4f, 6f, 6f)
                    box(4f, 14f, 6f, 6f)
                    box(14f, 14f, 6f, 6f)
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 760)
@Composable
fun StudyCalendarScreenPreview() {
    StudyCalendarScreen()
}

class StudyCalendar : ComponentActivity() {
    private val viewModel: SessionViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LaunchedEffect(viewModel.error) {
                viewModel.error?.let { Toast.makeText(this@StudyCalendar, it, Toast.LENGTH_LONG).show() }
            }
            StudyCalendarScreen(
                sessions = viewModel.sessions,
                completedTasks = viewModel.tasks
                    .filter { it.done && it.completedAt > 0 }
                    .map { it.completedAt to it.title },
                onNavigate = { index ->
                    when (index) {
                        0 -> startActivity(Intent(this, todolist::class.java))
                        1 -> {}
                        2 -> startActivity(Intent(this, todolist::class.java))
                        3 -> startActivity(Intent(this, StudyStreaks::class.java
                        ))
                        4 -> startActivity(Intent(this, StudyStatistics::class.java))
                    }
                }
            )
        }
    }
}