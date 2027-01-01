package com.example.lockinsoniya

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lockinsoniya.ui.theme.LockInSoniyaTheme

private val CalBg = Color(0xFFEEEEF8)
private val CalInk = Color(0xFF111111)
private val CalMuted = Color(0xFF8A8A99)
private val CalDot = Color(0xFFF2707D)
private val CalYellow = Color(0xFFF9D76B)
private val CalPeach = Color(0xFFF9D9C0)

class StudyCalendar : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockInSoniyaTheme {
                StudyCalendarScreen()
            }
        }
    }
}

@Composable
fun StudyCalendarScreen() {
    var selected by remember { mutableIntStateOf(30) }

    val studyDays = setOf(
        1, 2, 5, 6, 7, 8, 9, 12, 13, 14, 15, 16,
        19, 20, 21, 22, 23, 26, 27, 28, 29, 30, 31
    )
    val firstDayOffset = 4
    val daysInMonth = 31
    val cells: List<Int?> = List(firstDayOffset) { null } + (1..daysInMonth).toList()
    val weekNames = listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")
    val selectedName = weekNames[(firstDayOffset + selected - 1) % 7]

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CalBg)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Text("Study Calendar", fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, color = CalInk)

            Spacer(Modifier.height(16.dp))

            Surface(
                shape = RoundedCornerShape(28.dp),
                color = Color.White,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Icon(Icons.Filled.ChevronLeft, contentDescription = "Previous month", tint = CalInk)
                        Text("October 2026", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = CalInk)
                        Icon(Icons.Filled.ChevronRight, contentDescription = "Next month", tint = CalInk)
                    }

                    Spacer(Modifier.height(12.dp))

                    Row(modifier = Modifier.fillMaxWidth()) {
                        listOf("S", "M", "T", "W", "T", "F", "S").forEach {
                            Text(
                                it,
                                modifier = Modifier.weight(1f),
                                textAlign = TextAlign.Center,
                                fontSize = 12.sp,
                                color = CalMuted
                            )
                        }
                    }

                    Spacer(Modifier.height(4.dp))

                    cells.chunked(7).forEach { week ->
                        Row(modifier = Modifier.fillMaxWidth()) {
                            week.forEach { day ->
                                DayCell(
                                    day = day,
                                    selected = day == selected,
                                    hasSession = day != null && day in studyDays,
                                    onClick = { if (day != null) selected = day },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            Surface(
                shape = RoundedCornerShape(28.dp),
                color = Color.White,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        "$selectedName $selected Oct",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = CalInk
                    )
                    Spacer(Modifier.height(12.dp))

                    if (selected in studyDays) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .width(4.dp)
                                    .height(32.dp)
                                    .clip(RoundedCornerShape(2.dp))
                                    .background(CalPeach)
                            )
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Physics session", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = CalInk)
                                Text("10:00 - 12:00", fontSize = 11.sp, color = CalMuted)
                            }
                            Text("2h", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = CalInk)
                        }

                        Spacer(Modifier.height(14.dp))
                        Text("Completed tasks", fontSize = 12.sp, fontWeight = FontWeight.Medium, color = CalMuted)
                        Spacer(Modifier.height(10.dp))
                        TaskRow("Submit lab report")
                        Spacer(Modifier.height(10.dp))
                        TaskRow("Read chapter 6")
                    } else {
                        Text("No sessions planned", fontSize = 14.sp, color = CalMuted)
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
private fun DayCell(
    day: Int?,
    selected: Boolean,
    hasSession: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.height(48.dp),
        contentAlignment = Alignment.Center
    ) {
        if (day != null) {
            Column(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(if (selected) CalInk else Color.Transparent)
                    .clickable(onClick = onClick),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    "$day",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (selected) Color.White else CalInk
                )
                Spacer(Modifier.height(2.dp))
                Box(
                    modifier = Modifier
                        .size(4.dp)
                        .clip(CircleShape)
                        .background(
                            when {
                                !hasSession -> Color.Transparent
                                selected -> CalYellow
                                else -> CalDot
                            }
                        )
                )
            }
        }
    }
}

@Composable
private fun TaskRow(text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(22.dp)
                .clip(CircleShape)
                .background(CalInk),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Filled.Check,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(14.dp)
            )
        }
        Spacer(Modifier.width(12.dp))
        Text(text, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = CalInk)
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 760)
@Composable
fun StudyCalendarPreview() {
    StudyCalendarScreen()
}