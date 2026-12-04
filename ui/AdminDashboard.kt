package com.example.lockin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class AdminDashboardActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DashboardBody()
        }
    }
}

// --- Colors used in the design ---
val YellowBg = Color(0xFFFFF59D)
val LightYellow = Color(0xFFFFF9C4)
val DarkText = Color(0xFF1F1F1F)
val LightText = Color(0xFF757575)
val PinkBg = Color(0xFFFCE4EC)
val LightGreyBg = Color(0xFFF5F5F5)
val YellowIcon = Color(0xFFFFD54F)

@Composable
fun DashboardBody() {
    Scaffold(
        containerColor = Color.White,
        bottomBar = { BottomNavigationBar() }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 20.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(30.dp))

            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("ADMIN", fontSize = 10.sp, color = LightText, fontWeight = FontWeight.Bold)
                    Text("Dashboard", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = DarkText)
                }
                // Notification Icon Placeholder
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color.White),
                    contentAlignment = Alignment.Center
                ) {
                    Text("🔔", fontSize = 20.sp)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Yellow Stats Card
            Card(
                colors = CardDefaults.cardColors(containerColor = YellowBg),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Total study hours on LockIn", fontSize = 12.sp, color = DarkText)
                        Text("• 99.9% Uptime • Optimal", fontSize = 10.sp, color = DarkText, fontWeight = FontWeight.Bold)
                    }
                    Text("550h", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = DarkText)

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(modifier = Modifier.fillMaxWidth()) {
                        // Inner Card 1
                        Card(
                            colors = CardDefaults.cardColors(containerColor = LightYellow),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f).height(80.dp)
                        ) {
                            Column(
                                modifier = Modifier.fillMaxSize().padding(12.dp),
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text("28", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = DarkText)
                                Text("Total registered users", fontSize = 10.sp, color = LightText)
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        // Inner Card 2
                        Card(
                            colors = CardDefaults.cardColors(containerColor = LightYellow),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f).height(80.dp)
                        ) {
                            Column(
                                modifier = Modifier.fillMaxSize().padding(12.dp),
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text("12", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = DarkText)
                                Text("Active today", fontSize = 10.sp, color = LightText)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Manage Section
            Text("MANAGE", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = LightText)
            Spacer(modifier = Modifier.height(12.dp))

            // Grid Layout (using Rows)
            Row(modifier = Modifier.fillMaxWidth()) {
                DashboardGridItem(
                    modifier = Modifier.weight(1f),
                    icon = "👥",
                    iconBg = PinkBg,
                    title = "Users",
                    subtitle = "View, block, delete"
                )
                Spacer(modifier = Modifier.width(16.dp))
                DashboardGridItem(
                    modifier = Modifier.weight(1f),
                    icon = "📊",
                    iconBg = LightYellow,
                    title = "Study Activity",
                    subtitle = "Hours & engagement"
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
                DashboardGridItem(
                    modifier = Modifier.weight(1f),
                    icon = "⚙️",
                    iconBg = LightGreyBg,
                    title = "Content & Music",
                    subtitle = "Subjects, music, resources"
                )
                Spacer(modifier = Modifier.width(16.dp))
                DashboardGridItem(
                    modifier = Modifier.weight(1f),
                    icon = "🔔",
                    iconBg = PinkBg,
                    title = "Motivation & Alerts",
                    subtitle = "Messages & notifications"
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Reports & Analytics Wide Card
            Card(
                colors = CardDefaults.cardColors(containerColor = LightGreyBg),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth().height(80.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxSize().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.size(40.dp).clip(RoundedCornerShape(8.dp)).background(YellowIcon),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("📈", fontSize = 20.sp)
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Reports & Analytics", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = DarkText)
                        Text("DAU/WAU & activity reports", fontSize = 11.sp, color = LightText)
                    }
                    Text(">", fontSize = 18.sp, color = LightText)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Recent Activity Section
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("RECENT ACTIVITY", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = LightText)
                Text("See all", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = DarkText)
            }
            Spacer(modifier = Modifier.height(12.dp))

            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = androidx.compose.foundation.BorderStroke(1.dp, LightGreyBg),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    // Activity Item 1
                    Row(verticalAlignment = Alignment.Top) {
                        Box(
                            modifier = Modifier.size(8.dp).clip(CircleShape).background(YellowIcon).padding(top = 4.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("New user registered", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = DarkText)
                            Text("Aarav S. • 5 min ago", fontSize = 11.sp, color = LightText)
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    androidx.compose.material3.HorizontalDivider(color = LightGreyBg)
                    Spacer(modifier = Modifier.height(12.dp))

                    // Activity Item 2
                    Row(verticalAlignment = Alignment.Top) {
                        Box(
                            modifier = Modifier.size(8.dp).clip(CircleShape).background(PinkBg).padding(top = 4.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("Subject updated", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = DarkText)
                            Text("Mathematics • 18 min ago", fontSize = 11.sp, color = LightText)
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun DashboardGridItem(
    modifier: Modifier = Modifier,
    icon: String,
    iconBg: Color,
    title: String,
    subtitle: String
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, LightGreyBg),
        shape = RoundedCornerShape(16.dp),
        modifier = modifier.height(120.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Box(
                modifier = Modifier.size(32.dp).clip(RoundedCornerShape(8.dp)).background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Text(icon, fontSize = 16.sp)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = DarkText)
            Text(subtitle, fontSize = 10.sp, color = LightText, lineHeight = 12.sp)
        }
    }
}

@Composable
fun BottomNavigationBar() {
    Card(
        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp, horizontal = 24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            NavItem("🏠", "Home", isSelected = true)
            NavItem("👥", "Users", isSelected = false)
            NavItem("⚙️", "Content", isSelected = false)
            NavItem("🔔", "Alerts", isSelected = false)
        }
    }
}

@Composable
fun NavItem(icon: String, label: String, isSelected: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(if (isSelected) YellowBg else Color.Transparent),
            contentAlignment = Alignment.Center
        ) {
            Text(icon, fontSize = 18.sp)
        }
        Text(
            label,
            fontSize = 10.sp,
            color = if (isSelected) DarkText else LightText,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardPreview() {
    DashboardBody()
}