package com.example.lockin.view

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lockin.R
import com.example.lockin.model.SessionHistoryModel
import com.example.lockin.ui.theme.Blue
import com.example.lockin.ui.theme.Butter
import com.example.lockin.ui.theme.CardBorder
import com.example.lockin.ui.theme.Chocopie
import com.example.lockin.ui.theme.CreamLight
import com.example.lockin.ui.theme.LockInTheme
import com.example.lockin.ui.theme.SkyLight
import com.example.lockin.ui.theme.Track
import com.example.lockin.viewmodel.SessionHistoryViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class SessionHistory : ComponentActivity() {

    private val viewModel: SessionHistoryViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockInTheme {
                val context = LocalContext.current

                LaunchedEffect(viewModel.message) {
                    viewModel.message?.let {
                        Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
                        viewModel.clearMessage()
                    }
                }

                SessionHistoryBody(
                    sessions = viewModel.sessions,
                    onBack = { finish() },
                    onAddSamples = { viewModel.addSampleSessions() }
                )
            }
        }
    }
}

@Composable
fun SessionHistoryBody(
    sessions: List<SessionHistoryModel>,
    onBack: () -> Unit = {},
    onAddSamples: () -> Unit = {}
) {
    var selectedSubject by rememberSaveable { mutableStateOf<String?>(null) }
    var thisWeek by rememberSaveable { mutableStateOf(false) }
    var menuOpen by remember { mutableStateOf(false) }

    val weekStart = startOfWeek()
    val days = sessions
        .filter { selectedSubject == null || it.subjectName == selectedSubject }
        .filter { !thisWeek || it.startTime >= weekStart }
        .groupBy { dayLabel(it.startTime) }

    fun clearFilters() {
        selectedSubject = null
        thisWeek = false
    }

    CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides Dp.Unspecified) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(CreamLight)
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 10.dp)
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.size(50.dp).border(1.dp, CardBorder, CircleShape),
                    colors = IconButtonDefaults.iconButtonColors(containerColor = Color.White, contentColor = Chocopie)
                ) {
                    Icon(
                        painterResource(id = R.drawable.baseline_arrow_back_ios_24),
                        contentDescription = "Back",
                        modifier = Modifier.size(23.dp).padding(start = 4.dp)
                    )
                }
                Text(
                    "Session History",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = Chocopie,
                    modifier = Modifier.weight(1f).padding(start = 14.dp)
                )
                Box {
                    IconButton(
                        onClick = { menuOpen = true },
                        modifier = Modifier.size(48.dp).border(1.dp, CardBorder, CircleShape),
                        colors = IconButtonDefaults.iconButtonColors(containerColor = Color.White, contentColor = Chocopie)
                    ) {
                        Icon(
                            painterResource(id = R.drawable.baseline_filter_list_24),
                            contentDescription = "Filter",
                            modifier = Modifier.size(28.dp)
                        )
                    }
                    DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
                        DropdownMenuItem(
                            text = { Text("All subjects") },
                            onClick = {
                                selectedSubject = null
                                menuOpen = false
                            }
                        )
                        sessions.map { it.subjectName }.distinct().sorted().forEach { name ->
                            DropdownMenuItem(
                                text = { Text(name) },
                                onClick = {
                                    selectedSubject = name
                                    menuOpen = false
                                }
                            )
                        }
                    }
                }
            }

            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 6.dp)) {
                FilterChip(selectedSubject ?: "All subjects", selected = !thisWeek) { clearFilters() }
                FilterChip("This week", selected = thisWeek) { thisWeek = true }
                TextButton(
                    onClick = { clearFilters() },
                    modifier = Modifier.height(34.dp),
                    shape = RoundedCornerShape(20.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp),
                    colors = ButtonDefaults.textButtonColors(containerColor = Butter, contentColor = Chocopie)
                ) {
                    Text("Clear", fontSize = 13.sp, fontWeight = FontWeight.Medium)
                }
            }

            if (days.isEmpty()) {
                Text(
                    "No sessions to show.",
                    fontSize = 14.sp,
                    color = Chocopie,
                    modifier = Modifier.padding(20.dp)
                )
            }

            if (sessions.isEmpty()) {
                TextButton(onClick = onAddSamples, modifier = Modifier.padding(horizontal = 12.dp)) {
                    Text("Add test sessions", color = Chocopie, fontWeight = FontWeight.Bold)
                }
            }

            days.forEach { (label, entries) ->
                DayLabel(label, 14.dp)
                SessionCard {
                    entries.forEachIndexed { index, session ->
                        SessionEntry(
                            subject = session.subjectName,
                            time = "${clock(session.startTime)} – ${clock(session.endTime)}",
                            duration = duration(session),
                            barColor = barColor(session.colorIndex),
                            modifier = Modifier.padding(bottom = if (index == entries.lastIndex) 0.dp else 18.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun FilterChip(label: String, selected: Boolean, onClick: () -> Unit) {
    TextButton(
        onClick = onClick,
        modifier = Modifier.padding(end = 8.dp).height(34.dp)
            .border(1.dp, if (selected) Chocopie else CardBorder, RoundedCornerShape(20.dp)),
        shape = RoundedCornerShape(20.dp),
        contentPadding = PaddingValues(horizontal = 14.dp),
        colors = ButtonDefaults.textButtonColors(
            containerColor = if (selected) Chocopie else Color.White,
            contentColor = if (selected) Color.White else Chocopie
        )
    ) {
        Text(label, fontSize = 13.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun DayLabel(text: String, top: Dp) {
    Text(
        text,
        fontSize = 13.sp,
        color = Chocopie,
        modifier = Modifier.padding(start = 20.dp, top = top, bottom = 8.dp)
    )
}

@Composable
fun SessionCard(content: @Composable () -> Unit) {
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, CardBorder),
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)
    ) {
        Column(modifier = Modifier.padding(all = 16.dp)) {
            content()
        }
    }
}

@Composable
fun SessionEntry(
    subject: String,
    time: String,
    duration: String,
    barColor: Color,
    modifier: Modifier = Modifier
) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = modifier) {
        Spacer(
            modifier = Modifier.width(4.dp).height(34.dp)
                .clip(RoundedCornerShape(2.dp)).background(barColor)
        )
        Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
            Text(subject, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Chocopie)
            Text(time, fontSize = 12.sp, color = Chocopie)
        }
        Text(duration, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Chocopie)
    }
}

fun barColor(index: Int): Color =
    listOf(Chocopie, Butter, Blue, SkyLight, Track).getOrElse(index) { Chocopie }

fun clock(time: Long): String =
    SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(time))

fun duration(session: SessionHistoryModel): String {
    val minutes = (session.endTime - session.startTime) / 60000
    return if (minutes < 60) "${minutes}m"
    else "${minutes / 60}h ${(minutes % 60).toString().padStart(2, '0')}m"
}

fun dayLabel(time: Long): String {
    val format = SimpleDateFormat("EEE d MMM", Locale.ENGLISH)
    val date = format.format(Date(time))
    val day = Calendar.getInstance()
    val today = format.format(day.time)
    day.add(Calendar.DAY_OF_YEAR, -1)
    val yesterday = format.format(day.time)
    return when (date) {
        today -> "Today · $date"
        yesterday -> "Yesterday · $date"
        else -> date
    }
}

fun startOfWeek(): Long = Calendar.getInstance().apply {
    set(Calendar.DAY_OF_WEEK, firstDayOfWeek)
    set(Calendar.HOUR_OF_DAY, 0)
    set(Calendar.MINUTE, 0)
    set(Calendar.SECOND, 0)
    set(Calendar.MILLISECOND, 0)
}.timeInMillis

@Preview
@Composable
fun SessionHistoryPreview() {
    val now = System.currentTimeMillis()
    LockInTheme {
        SessionHistoryBody(
            sessions = listOf(
                SessionHistoryModel("1", "", "Calculus", 0, now - 5400000, now),
                SessionHistoryModel("2", "", "Biology", 1, now - 9000000, now - 5700000)
            )
        )
    }
}