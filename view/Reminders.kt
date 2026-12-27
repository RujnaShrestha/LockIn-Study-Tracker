package com.example.lockinkashyabi.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.TaskAlt
import androidx.compose.material.icons.outlined.TrackChanges
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lockinkashyabi.model.ReminderModel
import com.example.lockinkashyabi.ui.theme.LockInColors
import com.example.lockinkashyabi.viewmodel.RemindersUiState
import com.example.lockinkashyabi.viewmodel.RemindersViewModel

@Composable
fun RemindersScreen(
    onBack: () -> Unit,
    onSelectTab: (Int) -> Unit = {},
    viewModel: RemindersViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()
    RemindersScreenContent(
        state = state,
        onBack = onBack,
        onToggle = viewModel::toggleReminder,
        onOpenAdd = viewModel::openAddDialog,
        onCloseAdd = viewModel::closeAddDialog,
        onTitleChange = viewModel::onNewTitleChange,
        onScheduleChange = viewModel::onNewScheduleChange,
        onAddReminder = viewModel::addReminder,
        onSelectTab = onSelectTab
    )
}

@Composable
fun RemindersScreenContent(
    state: RemindersUiState,
    onBack: () -> Unit,
    onToggle: (ReminderModel, Boolean) -> Unit,
    onOpenAdd: () -> Unit,
    onCloseAdd: () -> Unit,
    onTitleChange: (String) -> Unit,
    onScheduleChange: (String) -> Unit,
    onAddReminder: () -> Unit,
    onSelectTab: (Int) -> Unit = {}
) {
    Column(
        Modifier
            .fillMaxSize()
            .background(LockInColors.Background)
            .statusBarsPadding()
            .navigationBarsPadding()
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
            itemsIndexed(state.reminders) { index, r ->
                val badgeColor = if (index % 2 == 0) LockInColors.Yellow else LockInColors.Blue
                val icon = when (r.iconType) {
                    "Checklist" -> Icons.Outlined.TaskAlt
                    "Goal" -> Icons.Outlined.TrackChanges
                    "Notifications" -> Icons.Outlined.Notifications
                    else -> Icons.Outlined.Schedule
                }

                LockInCard {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            Modifier
                                .size(38.dp)
                                .background(badgeColor, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                icon,
                                contentDescription = null,
                                tint = LockInColors.Brown,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(
                                r.title,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = LockInColors.Brown
                            )
                            Spacer(Modifier.height(2.dp))
                            Text(r.schedule, fontSize = 11.sp, color = LockInColors.Muted)
                        }
                        Switch(
                            checked = r.enabled,
                            onCheckedChange = { onToggle(r, it) },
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

        PrimaryButton(
            "+ Add reminder",
            onOpenAdd,
            Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
        )

        LockInBottomBar(selectedIndex = 1, onSelectIndex = onSelectTab)
    }

    if (state.showAddDialog) {
        AlertDialog(
            onDismissRequest = onCloseAdd,
            title = { Text("New Reminder", color = LockInColors.Brown, fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = state.newTitle,
                        onValueChange = onTitleChange,
                        label = { Text("Title (e.g. Math practice)") },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = lockInFieldColors()
                    )
                    OutlinedTextField(
                        value = state.newSchedule,
                        onValueChange = onScheduleChange,
                        label = { Text("Schedule (e.g. Every day - 7:00 PM)") },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = lockInFieldColors()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = onAddReminder,
                    colors = ButtonDefaults.buttonColors(containerColor = LockInColors.Brown)
                ) {
                    Text("Add")
                }
            },
            dismissButton = {
                TextButton(onClick = onCloseAdd) { Text("Cancel", color = LockInColors.Brown) }
            },
            containerColor = LockInColors.Card
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun RemindersPreview() {
    MaterialTheme {
        RemindersScreenContent(
            state = RemindersUiState(
                reminders = listOf(
                    ReminderModel("1", "Study session", "Every day - 6:00 PM", true, "Schedule"),
                    ReminderModel("2", "Unfinished tasks", "Every day - 8:00 PM", true, "Checklist"),
                    ReminderModel("3", "Daily goal not met", "Every day - 9:00 PM", true, "Goal"),
                    ReminderModel("4", "Weekend review", "Sat - 10:00 AM", false, "Notifications")
                )
            ),
            onBack = {},
            onToggle = { _, _ -> },
            onOpenAdd = {},
            onCloseAdd = {},
            onTitleChange = {},
            onScheduleChange = {},
            onAddReminder = {}
        )
    }
}
