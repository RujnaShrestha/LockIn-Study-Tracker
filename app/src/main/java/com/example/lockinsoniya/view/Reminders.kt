package com.example.lockinsoniya.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val ReminderBg = Color(0xFFFAF9F4)
private val ReminderDark = Color(0xFF453030)
private val ReminderText = Color(0xFF2B1D1D)
private val ReminderMuted = Color(0xFF6F5F5F)
private val ReminderBorder = Color(0xFFE8E2DE)
private val ReminderYellow = Color(0xFFFFEFB8)
private val ReminderBlue = Color(0xFFC9DEEB)
private val ReminderOff = Color(0xFFEBE0E0)

private enum class ReminderIcon { HOME, CLOCK, CHECK, TARGET, BELL, CHART, GRID }

@Composable
fun RemindersScreen(
    onBack: () -> Unit = {},
    onAddReminder: () -> Unit = {},
    onNavigate: (Int) -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ReminderBg)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 12.dp)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(top = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ReminderHeader(onBack)
            Text(
                "Get nudged to study, finish tasks and hit your goal.",
                fontSize = 12.sp,
                color = ReminderMuted,
                modifier = Modifier.padding(vertical = 4.dp)
            )
            ReminderCard("Study session", "Every day · 6:00 PM", ReminderIcon.CLOCK, ReminderYellow, true)
            ReminderCard("Unfinished tasks", "Every day · 8:00 PM", ReminderIcon.CHECK, ReminderBlue, true)
            ReminderCard("Daily goal not met", "Every day · 9:00 PM", ReminderIcon.TARGET, ReminderYellow, true)
            ReminderCard("Weekend review", "Sat · 10:00 AM", ReminderIcon.BELL, ReminderBlue, false)

            Button(
                onClick = onAddReminder,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp)
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ReminderDark,
                    contentColor = Color.White
                )
            ) {
                Text("+ Add reminder", fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
        }

        ReminderBottomBar(onNavigate)
    }
}

@Composable
private fun ReminderHeader(onBack: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Color.White)
                .border(1.dp, ReminderBorder, CircleShape)
                .clickable(onClickLabel = "Back", onClick = onBack),
            contentAlignment = Alignment.Center
        ) {
            Text("‹", fontSize = 24.sp, color = ReminderText)
        }
        Spacer(Modifier.width(12.dp))
        Text("Reminders", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = ReminderText)
    }
}

@Composable
private fun ReminderCard(
    title: String,
    time: String,
    icon: ReminderIcon,
    iconColor: Color,
    initiallyOn: Boolean
) {
    var isOn by rememberSaveable { mutableStateOf(initiallyOn) }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        border = BorderStroke(1.dp, ReminderBorder)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .background(iconColor, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                ReminderGlyph(icon)
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = ReminderText)
                Text(time, fontSize = 11.sp, color = ReminderMuted)
            }
            Switch(
                checked = isOn,
                onCheckedChange = { isOn = it },
                thumbContent = {},
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = ReminderDark,
                    checkedBorderColor = ReminderDark,
                    uncheckedThumbColor = Color.White,
                    uncheckedTrackColor = ReminderOff,
                    uncheckedBorderColor = ReminderOff
                )
            )
        }
    }
}

@Composable
private fun ReminderBottomBar(onNavigate: (Int) -> Unit) {
    val items = listOf(
        ReminderIcon.HOME,
        ReminderIcon.CLOCK,
        ReminderIcon.CHECK,
        ReminderIcon.CHART,
        ReminderIcon.GRID
    )

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(50),
        color = Color.White,
        border = BorderStroke(1.dp, ReminderBorder)
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            items.forEachIndexed { index, icon ->
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(if (icon == ReminderIcon.GRID) ReminderBlue else Color.Transparent)
                        .clickable(onClickLabel = icon.name) { onNavigate(index) },
                    contentAlignment = Alignment.Center
                ) {
                    ReminderGlyph(icon)
                }
            }
        }
    }
}

@Composable
private fun ReminderGlyph(icon: ReminderIcon) {
    Canvas(modifier = Modifier.size(18.dp)) {
        scale(size.width / 24f, pivot = Offset.Zero) {
            val color = ReminderText
            val line = Stroke(width = 2f, cap = StrokeCap.Round, join = StrokeJoin.Round)

            fun segment(x1: Float, y1: Float, x2: Float, y2: Float) =
                drawLine(color, Offset(x1, y1), Offset(x2, y2), 2f, StrokeCap.Round)

            fun box(x: Float, y: Float, w: Float, h: Float) =
                drawRoundRect(color, Offset(x, y), Size(w, h), CornerRadius(1.5f), line)

            when (icon) {
                ReminderIcon.CLOCK -> {
                    drawCircle(color, 9f, Offset(12f, 12f), style = line)
                    segment(12f, 7f, 12f, 12f)
                    segment(12f, 12f, 15f, 14f)
                }
                ReminderIcon.CHECK -> {
                    box(4f, 4f, 16f, 16f)
                    segment(8f, 12f, 11f, 15f)
                    segment(11f, 15f, 16f, 9f)
                }
                ReminderIcon.TARGET -> {
                    drawCircle(color, 9f, Offset(12f, 12f), style = line)
                    drawCircle(color, 5f, Offset(12f, 12f), style = line)
                    drawCircle(color, 1.5f, Offset(12f, 12f))
                }
                ReminderIcon.BELL -> {
                    val bell = Path().apply {
                        moveTo(4f, 17f)
                        lineTo(6f, 15f)
                        lineTo(6f, 10f)
                        cubicTo(6f, 2f, 18f, 2f, 18f, 10f)
                        lineTo(18f, 15f)
                        lineTo(20f, 17f)
                        close()
                    }
                    drawPath(bell, color, style = line)
                    segment(10f, 20.5f, 14f, 20.5f)
                }
                ReminderIcon.HOME -> {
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
                ReminderIcon.CHART -> {
                    segment(6f, 12f, 6f, 20f)
                    segment(12f, 4f, 12f, 20f)
                    segment(18f, 9f, 18f, 20f)
                }
                ReminderIcon.GRID -> {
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
fun RemindersScreenPreview() {
    RemindersScreen()
}