package com.example.lockinkashyabi.ui.theme.ui.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.CheckBox
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


private val Cream = Color(0xFFFBF3E0)
private val Yellow = Color(0xFFF8D96B)
private val Pink = Color(0xFFF4B8DC)
private val Ink = Color(0xFF111111)
private val Teal = Color(0xFFA8E6D6)
private val Red = Color(0xFFF47C7C)
private val Muted = Color(0xFF6E6E6E)


data class ActiveChallenge(
    val title: String,
    val subtitle: String,
    val currentDay: Int,
    val totalDays: Int,
    val color: Color,
    val status: String = "On track"
) {
    val progress: Float get() = currentDay.toFloat() / totalDays
    val percent: Int get() = (progress * 100).toInt()
}

data class FinishedChallenge(val title: String, val completed: Boolean)


@Composable
fun ChallengesScreen(
    active: List<ActiveChallenge> = sampleActive,
    finished: List<FinishedChallenge> = sampleFinished,
    onBack: () -> Unit = {},
    onAdd: () -> Unit = {},
    onCreate: () -> Unit = {}
) {
    var selectedTab by remember { mutableIntStateOf(3) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding(),
            contentPadding = PaddingValues(
                start = 24.dp, end = 24.dp, top = 16.dp, bottom = 120.dp
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item { Header(onBack, onAdd) }

            item { SectionLabel("Active challenges") }
            items(active) { ActiveChallengeCard(it) }

            item {
                Spacer(Modifier.height(4.dp))
                SectionLabel("Finished")
            }
            items(finished) { FinishedChallengeRow(it) }

            item {
                Spacer(Modifier.height(4.dp))
                Button(
                    onClick = onCreate,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(28.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Ink,
                        contentColor = Color.White
                    )
                ) {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "Create challenge",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        BottomNavPill(
            selected = selectedTab,
            onSelect = { selectedTab = it },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 16.dp)
        )
    }
}

@Composable
private fun Header(onBack: () -> Unit, onAdd: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Color.White)
                .clickable(onClick = onBack),
            contentAlignment = Alignment.Center
        ) {

            Icon(
                Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = Ink,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(Modifier.width(12.dp))
        Text(
            "Challenges",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Ink,
            modifier = Modifier.weight(1f)
        )
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Ink)
                .clickable(onClick = onAdd),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Default.Add,
                contentDescription = "Add",
                tint = Color.White,
                modifier = Modifier.size(22.dp)
            )
        }
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        text,
        fontSize = 13.sp,
        fontWeight = FontWeight.Medium,
        color = Muted
    )
}

@Composable
private fun StatusChip(
    text: String,
    background: Color,
    textColor: Color = Ink
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(background)
            .padding(horizontal = 12.dp, vertical = 5.dp)
    ) {
        Text(
            text,
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium,
            color = textColor
        )
    }
}

@Composable
private fun ActiveChallengeCard(challenge: ActiveChallenge) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(challenge.color)
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.Top) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    challenge.title,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = Ink
                )
                Text(
                    challenge.subtitle,
                    fontSize = 12.sp,
                    color = Ink
                )
            }
            StatusChip(challenge.status, Color.White)
        }

        Spacer(Modifier.height(14.dp))

        LinearProgressIndicator(
            progress = { challenge.progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(CircleShape),
            color = Ink,
            trackColor = Color.White,
            strokeCap = StrokeCap.Round,
            gapSize = 0.dp,
            drawStopIndicator = {}
        )

        Spacer(Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                "Day ${challenge.currentDay} of ${challenge.totalDays}",
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = Ink
            )
            Text(
                "${challenge.percent}%",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Ink
            )
        }
    }
}

@Composable
private fun FinishedChallengeRow(item: FinishedChallenge) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color.White)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(30.dp)
                .clip(CircleShape)
                .background(if (item.completed) Teal else Red),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = if (item.completed) Icons.Default.Check else Icons.Default.Close,
                contentDescription = null,
                tint = Ink,
                modifier = Modifier.size(18.dp)
            )
        }
        Spacer(Modifier.width(12.dp))
        Text(
            item.title,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Ink,
            modifier = Modifier.weight(1f)
        )
        StatusChip(
            text = if (item.completed) "Completed" else "Failed",
            background = if (item.completed) Teal else Red
        )
    }
}

@Composable
private fun BottomNavPill(
    selected: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val icons: List<ImageVector> = listOf(
        Icons.Outlined.Home,
        Icons.Outlined.Schedule,
        Icons.Outlined.CheckBox,
        Icons.Outlined.BarChart,
        Icons.Outlined.GridView
    )

    Row(
        modifier = modifier
            .shadow(12.dp, RoundedCornerShape(50))
            .clip(RoundedCornerShape(50))
            .background(Color.White)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        icons.forEachIndexed { index, icon ->
            val isSelected = index == selected
            Box(
                modifier = Modifier
                    .size(if (isSelected) 46.dp else 40.dp)
                    .clip(CircleShape)
                    .background(if (isSelected) Lavender else Color.Transparent)
                    .clickable { onSelect(index) },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    icon,
                    contentDescription = null,
                    tint = Ink,
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}


private val sampleActive = listOf(
    ActiveChallenge("2 hours daily", "7-day streak challenge", 5, 7, Yellow),
    ActiveChallenge("Read 30 pages daily", "14-day challenge", 9, 14, Pink)
)

private val sampleFinished = listOf(
    FinishedChallenge("3 hours daily · 5 days", true),
    FinishedChallenge("No phone for 3 days", false)
)

@Preview(showBackground = true, widthDp = 360, heightDp = 780)
@Composable
private fun ChallengesScreenPreview() {
    MaterialTheme { ChallengesScreen() }
}