package com.example.lockin_safalta.view

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ShowChart
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.People
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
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
import com.example.lockin_safalta.ui.theme.LockBg
import com.example.lockin_safalta.ui.theme.LockBlue
import com.example.lockin_safalta.ui.theme.LockBorder
import com.example.lockin_safalta.ui.theme.LockBrown
import com.example.lockin_safalta.ui.theme.LockInk
import com.example.lockin_safalta.ui.theme.LockMuted
import com.example.lockin_safalta.ui.theme.LockYellow
import com.example.lockin_safalta.ui.theme.LockinsafaltaTheme

class AdminDashboardActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockinsafaltaTheme {
                AdminDashboardScreen(
                    onUsers = { startActivity(Intent(this, AdminUserActivity::class.java)) },
                    onMotivation = { startActivity(Intent(this, MotivationAndFocusPage::class.java)) },
                    onComingSoon = { name ->
                        Toast.makeText(this, "$name screen coming soon", Toast.LENGTH_SHORT).show()
                    }
                )
            }
        }
    }
}

@Composable
fun AdminDashboardScreen(
    onUsers: () -> Unit = {},
    onMotivation: () -> Unit = {},
    onComingSoon: (String) -> Unit = {}
) {
    Scaffold(
        containerColor = LockBg,
        contentColor = LockInk,
        bottomBar = {
            DashBottomNav(selected = 0) { index ->
                when (index) {
                    1 -> onUsers()
                    2 -> onComingSoon("Content")
                    3 -> onComingSoon("Alerts")
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
            DashHeader(onBell = { onComingSoon("Notifications") })
            Spacer(Modifier.height(16.dp))
            DashHeroCard()
            Spacer(Modifier.height(20.dp))

            DashSectionLabel("MANAGE")
            Spacer(Modifier.height(8.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                DashManageCard(
                    title = "Users",
                    subtitle = "View, block, delete",
                    circleColor = LockBlue,
                    modifier = Modifier.weight(1f),
                    onClick = onUsers
                ) { DashIcon(Icons.Outlined.People) }
                DashManageCard(
                    title = "Study Activity",
                    subtitle = "Hours & engagement",
                    circleColor = LockYellow,
                    modifier = Modifier.weight(1f),
                    onClick = { onComingSoon("Study Activity") }
                ) { DashIcon(Icons.Outlined.BarChart) }
            }
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                DashManageCard(
                    title = "Content & Music",
                    subtitle = "Subjects, music, resources",
                    circleColor = LockYellow,
                    modifier = Modifier.weight(1f),
                    onClick = { onComingSoon("Content & Music") }
                ) { DashIcon(Icons.Outlined.Layers) }
                DashManageCard(
                    title = "Motivation & Alerts",
                    subtitle = "Messages & notifications",
                    circleColor = LockBlue,
                    modifier = Modifier.weight(1f),
                    onClick = onMotivation
                ) {
                    Text("99", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = LockInk)
                }
            }
            Spacer(Modifier.height(12.dp))
            DashReportsCard(onClick = { onComingSoon("Reports & Analytics") })

            Spacer(Modifier.height(20.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                DashSectionLabel("RECENT ACTIVITY")
                Text(
                    "See all",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = LockInk,
                    modifier = Modifier.clickable { onComingSoon("Recent activity") }
                )
            }
            Spacer(Modifier.height(8.dp))
            DashRecentActivityCard()
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun DashHeader(onBell: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text("ADMIN", fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = LockMuted)
            Text("Dashboard", fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, color = LockInk)
        }
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(Color.White)
                .border(1.dp, LockBorder, CircleShape)
                .clickable { onBell() },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Outlined.Notifications,
                contentDescription = "Notifications",
                tint = LockInk,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
private fun DashHeroCard() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(26.dp))
            .background(LockYellow)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Total study hours on LockIn",
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                color = LockInk
            )
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(Color.White)
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            ) {
                Text(
                    "99.8% Uptime \u00B7 Optimal",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = LockInk
                )
            }
        }
        Text(
            "550h",
            fontSize = 40.sp,
            fontWeight = FontWeight.ExtraBold,
            color = LockInk,
            modifier = Modifier.padding(vertical = 8.dp)
        )
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            DashStatBox("28", "Total registered users", Modifier.weight(1f))
            DashStatBox("12", "Active today", Modifier.weight(1f))
        }
    }
}

@Composable
private fun DashStatBox(number: String, label: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White)
            .padding(horizontal = 14.dp, vertical = 12.dp)
    ) {
        Text(number, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = LockInk)
        Text(label, fontSize = 11.sp, color = LockInk)
    }
}

@Composable
private fun DashSectionLabel(text: String) {
    Text(text, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = LockMuted)
}

@Composable
private fun DashIcon(icon: ImageVector) {
    Icon(icon, contentDescription = null, tint = LockInk, modifier = Modifier.size(18.dp))
}

@Composable
private fun DashIconCircle(color: Color, content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .size(36.dp)
            .clip(CircleShape)
            .background(color),
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}

@Composable
private fun DashManageCard(
    title: String,
    subtitle: String,
    circleColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    iconContent: @Composable () -> Unit
) {
    Surface(
        modifier = modifier
            .height(140.dp)
            .clip(RoundedCornerShape(24.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        color = Color.White,
        border = BorderStroke(1.dp, LockBorder)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            DashIconCircle(circleColor, iconContent)
            Column {
                Text(title, fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = LockInk)
                Text(subtitle, fontSize = 11.sp, color = LockMuted)
            }
        }
    }
}

@Composable
private fun DashReportsCard(onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(22.dp),
        color = Color.White,
        border = BorderStroke(1.dp, LockBorder)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            DashIconCircle(LockYellow) { DashIcon(Icons.AutoMirrored.Outlined.ShowChart) }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("Reports & Analytics", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = LockInk)
                Text("DAU/WAU & activity reports", fontSize = 11.sp, color = LockMuted)
            }
            Icon(
                Icons.Filled.ChevronRight,
                contentDescription = null,
                tint = LockInk,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
private fun DashRecentActivityCard() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        color = Color.White,
        border = BorderStroke(1.dp, LockBorder)
    ) {
        Column(modifier = Modifier.padding(vertical = 6.dp)) {
            DashActivityRow("New user registered", "Aarav S. \u00B7 5 min ago", LockYellow)
            DashActivityRow("Subject updated", "Mathematics \u00B7 18 min ago", LockBlue)
        }
    }
}

@Composable
private fun DashActivityRow(title: String, subtitle: String, dotColor: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(dotColor)
        )
        Spacer(Modifier.width(12.dp))
        Column {
            Text(title, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = LockInk)
            Text(subtitle, fontSize = 11.sp, color = LockMuted)
        }
    }
}

@Composable
private fun DashBottomNav(selected: Int, onSelect: (Int) -> Unit) {
    data class Item(val label: String, val icon: ImageVector)
    val items = listOf(
        Item("Home", Icons.Outlined.Home),
        Item("Users", Icons.Outlined.People),
        Item("Content", Icons.Outlined.Layers),
        Item("Alerts", Icons.Outlined.Notifications)
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(32.dp),
            color = LockBrown,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                items.forEachIndexed { index, item ->
                    val isSelected = selected == index
                    val tint = if (isSelected) LockInk else Color.White
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(if (isSelected) LockYellow else Color.Transparent)
                            .clickable { onSelect(index) }
                            .padding(horizontal = 8.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(item.icon, item.label, tint = tint, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(
                            item.label,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = tint,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 780)
@Composable
fun AdminDashboardPreview() {
    LockinsafaltaTheme {
        AdminDashboardScreen()
    }
}