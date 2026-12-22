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
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lockinkashyabi.ui.theme.LockInColors

enum class MoreDestination(val label: String, val icon: ImageVector) {
    Subjects("Subjects", Icons.Filled.MenuBook),
    SessionHistory("Session history", Icons.Filled.History),
    Calendar("Calendar", Icons.Filled.CalendarMonth),
    DailyGoal("Daily goal", Icons.Filled.Flag),
    Challenges("Challenges", Icons.Filled.EmojiEvents),
    Reminders("Reminders", Icons.Filled.Notifications),
    StudyJournal("Study journal", Icons.Filled.Book),
    NotesFiles("Notes & files", Icons.Filled.Description),
    MusicLibrary("Music library", Icons.Filled.MusicNote),
    Pomodoro("Pomodoro", Icons.Filled.Timer)
}

@Composable
fun MoreScreen(
    userName: String = "Alex Rivera",
    userEmail: String = "alex@university.edu",
    onEditProfile: () -> Unit = {},
    onNavigate: (MoreDestination) -> Unit = {}
) {
    Column(
        Modifier.fillMaxSize().background(LockInColors.Background).statusBarsPadding().navigationBarsPadding()
    ) {
        ScreenHeader("More")
        Column(
            Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Profile card
            Row(
                Modifier
                    .fillMaxWidth()
                    .background(LockInColors.Yellow, RoundedCornerShape(18.dp))
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    Modifier.size(42.dp).background(LockInColors.Card, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        userName.firstOrNull()?.uppercase() ?: "?",
                        fontWeight = FontWeight.Bold,
                        color = LockInColors.Brown
                    )
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(userName, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = LockInColors.Brown)
                    Text(userEmail, fontSize = 11.sp, color = LockInColors.Brown.copy(alpha = 0.7f))
                }
                SmallCircleButton(Icons.Filled.Edit, "Edit profile", onEditProfile)
            }

            // Two-column grid
            MoreDestination.entries.chunked(2).forEachIndexed { rowIndex, row ->
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    row.forEachIndexed { colIndex, item ->
                        val tint = if ((rowIndex + colIndex) % 2 == 0) LockInColors.Blue else LockInColors.Yellow
                        Row(
                            Modifier
                                .weight(1f)
                                .background(LockInColors.Card, RoundedCornerShape(14.dp))
                                .border(1.dp, LockInColors.Border, RoundedCornerShape(14.dp))
                                .clickable { onNavigate(item) }
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                Modifier.size(28.dp).background(tint, CircleShape),
                                contentAlignment = Alignment.Center
                            ) { Icon(item.icon, null, tint = LockInColors.Brown, modifier = Modifier.size(15.dp)) }
                            Spacer(Modifier.width(8.dp))
                            Text(item.label, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = LockInColors.Brown)
                        }
                    }
                    if (row.size == 1) Spacer(Modifier.weight(1f))
                }
            }
            Spacer(Modifier.height(8.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MorePreview() {
    MaterialTheme {
        MoreScreen()
    }
}
