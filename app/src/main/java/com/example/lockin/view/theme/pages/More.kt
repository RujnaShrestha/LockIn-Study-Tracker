package com.example.lockinkashyabi.ui.`LockIn-Study-Tracker`.ui.theme.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.FormatListBulleted
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


private val ScreenBg = Color(0xFFEEECF7)
private val ProfileYellow = Color(0xFFF9D96E)
private val InkDark = Color(0xFF1A1A1A)
private val NavActive = Color(0xFFD5CEF5)

data class MoreItem(
    val title: String,
    val icon: ImageVector,
    val tileColor: Color,
    val iconTint: Color = InkDark
)

private val moreItems = listOf(
    MoreItem("Subjects", Icons.Outlined.Layers, Color(0xFFF6BFE0)),
    MoreItem("Session history", Icons.AutoMirrored.Outlined.FormatListBulleted, Color(0xFFD2CCF7)),
    MoreItem("Calendar", Icons.Outlined.CalendarMonth, Color(0xFFABE3D3)),
    MoreItem("Daily goal", Icons.Outlined.TrackChanges, Color(0xFFFBD9C0)),
    MoreItem("Challenges", Icons.Outlined.EmojiEvents, Color(0xFFF9D96E)),
    MoreItem("Reminders", Icons.Outlined.NotificationsNone, Color(0xFFBBCBF2)),
    MoreItem("Study journal", Icons.Outlined.ChatBubbleOutline, Color(0xFFEAB5B0)),
    MoreItem("Notes & files", Icons.Outlined.Description, Color(0xFFA6BC7C)),
    MoreItem("Music library", Icons.Outlined.MusicNote, Color(0xFFB9B1EE)),
    MoreItem("Pomodoro", Icons.Outlined.Schedule, Color(0xFFF6BFE0)),
)

@Composable
fun MoreScreen(
    name: String = "Alex Rivera",
    email: String = "alex@university.edu",
    onEditProfile: () -> Unit = {},
    onItemClick: (MoreItem) -> Unit = {},
    onNavSelected: (Int) -> Unit = {},
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ScreenBg)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 22.dp)
        ) {
            Spacer(Modifier.height(16.dp))

            ProfileCard(name, email, onEditProfile)

            Spacer(Modifier.height(14.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 120.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(moreItems) { item ->
                    MoreTile(item) { onItemClick(item) }
                }
            }
        }

        BottomNavBar(
            selectedIndex = 4,
            onSelected = onNavSelected,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 16.dp)
        )
    }
}

@Composable
private fun ProfileCard(name: String, email: String, onEdit: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(ProfileYellow)
            .padding(horizontal = 16.dp, vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = name.first().uppercase(),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = InkDark
            )
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(name, fontSize = 17.sp, fontWeight = FontWeight.ExtraBold, color = InkDark)
            Text(email, fontSize = 13.sp, fontWeight = FontWeight.Medium, color = InkDark)
        }
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .background(InkDark)
                .clickable(onClick = onEdit),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Outlined.Edit,
                contentDescription = "Edit profile",
                tint = Color.White,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
private fun MoreTile(item: MoreItem, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(58.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(Color.White)
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(item.tileColor),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                item.icon,
                contentDescription = null,
                tint = item.iconTint,
                modifier = Modifier.size(18.dp)
            )
        }
        Spacer(Modifier.width(10.dp))
        Text(
            text = item.title,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = InkDark,
            maxLines = 1
        )
    }
}

@Composable
private fun BottomNavBar(
    selectedIndex: Int,
    onSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val icons = listOf(
        Icons.Outlined.Home,
        Icons.Outlined.Schedule,
        Icons.Outlined.CheckBox,
        Icons.Outlined.BarChart,
        Icons.Outlined.GridView
    )
    Row(
        modifier = modifier
            .padding(horizontal = 22.dp)
            .fillMaxWidth()
            .shadow(10.dp, RoundedCornerShape(40.dp), ambientColor = Color(0x22000000))
            .clip(RoundedCornerShape(40.dp))
            .background(Color.White)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        icons.forEachIndexed { index, icon ->
            val selected = index == selectedIndex
            Box(
                modifier = Modifier
                    .size(width = 48.dp, height = 44.dp)
                    .clip(RoundedCornerShape(22.dp))
                    .background(if (selected) NavActive else Color.Transparent)
                    .clickable { onSelected(index) },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    icon,
                    contentDescription = null,
                    tint = if (selected) InkDark else Color(0xFF6B6B7B),
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 380, heightDp = 816)
@Composable
private fun MoreScreenPreview() {
    MaterialTheme { MoreScreen() }
}