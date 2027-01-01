package com.example.lockinkashyabi.view

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lockinkashyabi.ui.theme.LockInColors

import androidx.compose.material.icons.automirrored.outlined.MenuBook

enum class MoreDestination(
    val label: String,
    val icon: ImageVector,
    val badgeColor: Color
) {
    Subjects("Subjects", Icons.Outlined.Layers, LockInColors.Yellow),
    SessionHistory("Session history", Icons.Outlined.History, LockInColors.Blue),
    Calendar("Calendar", Icons.Outlined.CalendarToday, LockInColors.Blue),
    DailyGoal("Daily goal", Icons.Outlined.TrackChanges, LockInColors.Yellow),
    Challenges("Challenges", Icons.Outlined.EmojiEvents, LockInColors.Yellow),
    Reminders("Reminders", Icons.Outlined.Notifications, LockInColors.Blue),
    StudyJournal("Study journal", Icons.AutoMirrored.Outlined.MenuBook, LockInColors.Blue),
    NotesFiles("Notes & files", Icons.Outlined.Description, LockInColors.Yellow),
    MusicLibrary("Music library", Icons.Outlined.MusicNote, LockInColors.Yellow),
    Pomodoro("Pomodoro", Icons.Outlined.Timer, LockInColors.Blue)
}

@Composable
fun MoreScreen(
    userName: String = "Alex Rivera",
    userEmail: String = "alex@university.edu",
    onEditProfile: () -> Unit = {},
    onNavigate: (MoreDestination) -> Unit = {},
    onSelectTab: (Int) -> Unit = {}
) {
    Column(
        Modifier
            .fillMaxSize()
            .background(LockInColors.Background)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // Top Header Title matching design (large "More" text, no back button)
        Text(
            text = "More",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = LockInColors.Brown,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)
        )

        Column(
            Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Profile Card matching design
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(LockInColors.Yellow, RoundedCornerShape(22.dp))
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        userName.firstOrNull()?.uppercase() ?: "A",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = LockInColors.Brown
                    )
                }
                Spacer(Modifier.width(14.dp))
                Column(Modifier.weight(1f)) {
                    Text(
                        userName,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = LockInColors.Brown
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        userEmail,
                        fontSize = 12.sp,
                        color = LockInColors.Brown.copy(alpha = 0.75f)
                    )
                }
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(LockInColors.Brown)
                        .clickable(onClick = onEditProfile),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Filled.Edit,
                        contentDescription = "Edit profile",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Spacer(Modifier.height(4.dp))

            // 2-Column Navigation Grid matching design
            MoreDestination.entries.chunked(2).forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    row.forEach { item ->
                        Row(
                            modifier = Modifier
                                .weight(1f)
                                .background(LockInColors.Card, RoundedCornerShape(18.dp))
                                .border(1.dp, LockInColors.Border, RoundedCornerShape(18.dp))
                                .clickable { onNavigate(item) }
                                .padding(horizontal = 12.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .background(item.badgeColor, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = null,
                                    tint = LockInColors.Brown,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Spacer(Modifier.width(10.dp))
                            Text(
                                text = item.label,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = LockInColors.Brown
                            )
                        }
                    }
                    if (row.size == 1) {
                        Spacer(Modifier.weight(1f))
                    }
                }
            }

            Spacer(Modifier.height(8.dp))
        }

        LockInBottomBar(selectedIndex = 4, onSelectIndex = onSelectTab)
    }
}

@Preview(showBackground = true)
@Composable
private fun MorePreview() {
    MaterialTheme {
        MoreScreen()
    }
}
