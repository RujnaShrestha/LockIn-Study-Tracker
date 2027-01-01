package com.example.lockinkashyabi.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircleOutline
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lockinkashyabi.model.ChallengeModel
import com.example.lockinkashyabi.model.ChallengeStatus
import com.example.lockinkashyabi.ui.theme.LockInColors
import com.example.lockinkashyabi.viewmodel.StudyChallengesUiState
import com.example.lockinkashyabi.viewmodel.StudyChallengesViewModel

@Composable
fun StudyChallengesScreen(
    onBack: () -> Unit,
    onSelectTab: (Int) -> Unit = {},
    viewModel: StudyChallengesViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()

    StudyChallengesScreenContent(
        state = state,
        onBack = onBack,
        onOpenCreate = viewModel::openCreate,
        onCloseCreate = viewModel::closeCreate,
        onDismissError = viewModel::dismissError,
        onLogToday = viewModel::logToday,
        onDelete = viewModel::delete,
        onTitleChange = viewModel::onTitleChange,
        onSubtitleChange = viewModel::onSubtitleChange,
        onDaysChange = viewModel::onDaysChange,
        onCreateChallenge = viewModel::createChallenge,
        onSelectTab = onSelectTab
    )
}

@Composable
fun StudyChallengesScreenContent(
    state: StudyChallengesUiState,
    onBack: () -> Unit,
    onOpenCreate: () -> Unit,
    onCloseCreate: () -> Unit,
    onDismissError: () -> Unit,
    onLogToday: (ChallengeModel) -> Unit,
    onDelete: (ChallengeModel) -> Unit,
    onTitleChange: (String) -> Unit,
    onSubtitleChange: (String) -> Unit,
    onDaysChange: (String) -> Unit,
    onCreateChallenge: () -> Unit,
    onSelectTab: (Int) -> Unit = {}
) {
    Column(
        Modifier
            .fillMaxSize()
            .background(LockInColors.Background)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        ScreenHeader(
            title = "Challenges",
            onBack = onBack,
            trailing = {
                SmallCircleButton(Icons.Filled.Add, "Create challenge", onOpenCreate)
            }
        )

        state.errorMessage?.let {
            Box(
                Modifier
                    .padding(horizontal = 20.dp)
                    .fillMaxWidth()
                    .background(LockInColors.RedSoft, RoundedCornerShape(12.dp))
                    .padding(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(it, color = LockInColors.RedText, fontSize = 12.sp, modifier = Modifier.weight(1f))
                    TextButton(onClick = onDismissError) { Text("OK", color = LockInColors.RedText) }
                }
            }
            Spacer(Modifier.height(8.dp))
        }

        if (state.loading) {
            Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = LockInColors.Brown)
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item { SectionLabel("Active challenges") }
                if (state.active.isEmpty()) {
                    item {
                        Text(
                            "No active challenges yet. Tap + to start one.",
                            fontSize = 13.sp,
                            color = LockInColors.Muted
                        )
                    }
                }
                itemsIndexed(state.active, key = { _, c -> c.id }) { index, c ->
                    ActiveChallengeCard(
                        challenge = c,
                        container = if (index % 2 == 0) LockInColors.Yellow else LockInColors.Blue,
                        loggedToday = c.isLoggedOn(state.todayEpochDay),
                        onLog = { onLogToday(c) },
                        onDelete = { onDelete(c) }
                    )
                }

                item { SectionLabel("Finished") }
                if (state.finished.isEmpty()) {
                    item {
                        Text(
                            "No finished challenges yet.",
                            fontSize = 13.sp,
                            color = LockInColors.Muted
                        )
                    }
                }
                items(state.finished, key = { c -> c.id }) { c ->
                    FinishedChallengeRow(challenge = c, onDelete = { onDelete(c) })
                }
            }
        }

        LockInBottomBar(selectedIndex = 2, onSelectIndex = onSelectTab)
    }

    if (state.showCreate) {
        AlertDialog(
            onDismissRequest = onCloseCreate,
            title = { Text("New Challenge", color = LockInColors.Brown) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = state.newTitle,
                        onValueChange = onTitleChange,
                        label = { Text("Title (e.g. Read 30 mins)") },
                        isError = state.titleError != null,
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = lockInFieldColors()
                    )
                    state.titleError?.let { Text(it, color = LockInColors.RedText, fontSize = 11.sp) }

                    OutlinedTextField(
                        value = state.newSubtitle,
                        onValueChange = onSubtitleChange,
                        label = { Text("Subtitle (optional)") },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = lockInFieldColors()
                    )

                    OutlinedTextField(
                        value = state.newDays,
                        onValueChange = onDaysChange,
                        label = { Text("Duration in days") },
                        isError = state.daysError != null,
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp),
                        colors = lockInFieldColors()
                    )
                    state.daysError?.let { Text(it, color = LockInColors.RedText, fontSize = 11.sp) }
                }
            },
            confirmButton = {
                Button(
                    onClick = onCreateChallenge,
                    enabled = !state.saving,
                    colors = ButtonDefaults.buttonColors(containerColor = LockInColors.Brown)
                ) {
                    if (state.saving) CircularProgressIndicator(Modifier.size(16.dp), color = Color.White)
                    else Text("Create")
                }
            },
            dismissButton = {
                TextButton(onClick = onCloseCreate) { Text("Cancel", color = LockInColors.Brown) }
            },
            containerColor = LockInColors.Card
        )
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(text, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = LockInColors.Muted, modifier = Modifier.padding(top = 4.dp))
}

@Composable
private fun ActiveChallengeCard(
    challenge: ChallengeModel,
    container: Color,
    loggedToday: Boolean,
    onLog: () -> Unit,
    onDelete: () -> Unit
) {
    LockInCard(container = container) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(challenge.title, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = LockInColors.Brown)
                if (challenge.subtitle.isNotBlank()) {
                    Text(challenge.subtitle, fontSize = 12.sp, color = LockInColors.Brown.copy(alpha = 0.7f))
                }
            }
            Pill("Day ${challenge.daysCompleted}/${challenge.totalDays}", LockInColors.Card)
        }
        Spacer(Modifier.height(12.dp))
        LinearProgressIndicator(
            progress = { challenge.progress },
            modifier = Modifier.fillMaxWidth().height(8.dp).background(LockInColors.Border, RoundedCornerShape(50)),
            color = LockInColors.Brown,
            trackColor = Color.Transparent
        )
        Spacer(Modifier.height(4.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            Text("${(challenge.progress * 100).toInt()}%", fontSize = 11.sp, color = LockInColors.Brown)
        }
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = onLog, enabled = !loggedToday) {
                Icon(Icons.Filled.CheckCircleOutline, null, modifier = Modifier.size(16.dp), tint = LockInColors.Brown)
                Spacer(Modifier.width(6.dp))
                Text(
                    if (loggedToday) "Logged" else "Log today",
                    color = LockInColors.Brown,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 12.sp
                )
            }
            Spacer(Modifier.weight(1f))
            IconButton(onClick = onDelete) {
                Icon(Icons.Filled.Delete, "Delete", tint = LockInColors.Brown.copy(alpha = 0.6f), modifier = Modifier.size(18.dp))
            }
        }
    }
}

@Composable
private fun FinishedChallengeRow(challenge: ChallengeModel, onDelete: () -> Unit) {
    val completed = challenge.statusEnum == ChallengeStatus.COMPLETED
    LockInCard {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                if (completed) Icons.Filled.CheckCircleOutline else Icons.Filled.Close,
                null,
                tint = if (completed) LockInColors.GreenText else LockInColors.RedText,
                modifier = Modifier.size(20.dp)
            )
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Text(challenge.title, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = LockInColors.Brown)
                Text(
                    "${challenge.daysCompleted} of ${challenge.totalDays} days",
                    fontSize = 11.sp,
                    color = LockInColors.Muted
                )
            }
            Pill(
                if (completed) "Completed" else "Failed",
                if (completed) LockInColors.GreenSoft else LockInColors.RedSoft,
                if (completed) LockInColors.GreenText else LockInColors.RedText
            )
            IconButton(onClick = onDelete) {
                Icon(Icons.Filled.Delete, "Delete", tint = LockInColors.Muted, modifier = Modifier.size(18.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun StudyChallengesPreview() {
    MaterialTheme {
        StudyChallengesScreenContent(
            state = StudyChallengesUiState(
                loading = false,
                active = listOf(
                    ChallengeModel(
                        id = "1",
                        title = "Read 30 mins",
                        subtitle = "Atomic Habits",
                        totalDays = 30,
                        daysCompleted = 12,
                        startEpochDay = 0L,
                        lastLoggedEpochDay = 0L,
                        status = ChallengeStatus.ACTIVE.name
                    )
                ),
                finished = listOf(
                    ChallengeModel(
                        id = "2",
                        title = "Drink water",
                        subtitle = "3L daily",
                        totalDays = 7,
                        daysCompleted = 7,
                        startEpochDay = 0L,
                        lastLoggedEpochDay = 0L,
                        status = ChallengeStatus.COMPLETED.name
                    )
                ),
                todayEpochDay = 100L
            ),
            onBack = {},
            onOpenCreate = {},
            onCloseCreate = {},
            onDismissError = {},
            onLogToday = {},
            onDelete = {},
            onTitleChange = {},
            onSubtitleChange = {},
            onDaysChange = {},
            onCreateChallenge = {}
        )
    }
}
