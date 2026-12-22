package com.example.lockinkashyabi.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lockinkashyabi.ui.theme.LockInColors

data class ReminderItem(
    val icon: ImageVector,
    val title: String,
    val schedule: String,
    val enabled: Boolean,
    val tint: Color
)

@Composable
fun RemindersScreen(onBack: () -> Unit, onAddReminder: () -> Unit = {}) {
    val reminders = remember {
        mutableStateListOf(
            ReminderItem(Icons.Filled.Schedule, "Study session", "Every day · 6:30 PM", true, LockInColors.Yellow),
            ReminderItem(Icons.Filled.Checklist, "Unfinished tasks", "Every day · 8:00 PM", true, LockInColors.Blue),
            ReminderItem(Icons.Filled.Flag, "Daily goal not met", "Every day · 9:30 PM", true, LockInColors.Yellow),
            ReminderItem(Icons.Filled.Notifications, "Weekend review", "Sun · 10:00 AM", false, LockInColors.Blue)
        )
    }

    Column(
        Modifier.fillMaxSize().background(LockInColors.Background).statusBarsPadding().navigationBarsPadding()
    ) {
        ScreenHeader("Reminders", onBack)
        Text(
            "Get nudged to study, finish tasks and hit your goal.",
            fontSize = 12.sp,
            color = LockInColors.Muted,
            modifier = Modifier.padding(horizontal = 20.dp)
        )
        Spacer(Modifier.height(14.dp))
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            itemsIndexed(reminders) { index, r ->
                LockInCard {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            Modifier.size(38.dp).background(r.tint, CircleShape),
                            contentAlignment = Alignment.Center
                        ) { Icon(r.icon, null, tint = LockInColors.Brown, modifier = Modifier.size(18.dp)) }
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(r.title, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = LockInColors.Brown)
                            Text(r.schedule, fontSize = 11.sp, color = LockInColors.Muted)
                        }
                        Switch(
                            checked = r.enabled,
                            onCheckedChange = { reminders[index] = r.copy(enabled = it) },
                            colors = SwitchDefaults.colors(
                                checkedTrackColor = LockInColors.Brown,
                                checkedThumbColor = Color.White,
                                uncheckedTrackColor = LockInColors.Border,
                                uncheckedThumbColor = Color.White,
                                uncheckedBorderColor = Color.Transparent
                            )
                        )
                    }
                }
            }
        }
        PrimaryButton("+ Add reminder", onAddReminder, Modifier.padding(horizontal = 20.dp, vertical = 14.dp))
    }
}

@Preview(showBackground = true)
@Composable
private fun RemindersPreview() {
    MaterialTheme {
        RemindersScreen(onBack = {})
    }
}
