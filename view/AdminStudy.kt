package com.example.lockin.view

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import com.example.lockin.model.AdminStatsModel
import com.example.lockin.viewmodel.AdminStudyViewModel
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.lockin.R
import androidx.compose.ui.unit.sp
import com.example.lockin.ui.theme.Blue
import com.example.lockin.ui.theme.Butter
import com.example.lockin.ui.theme.CardBorder
import com.example.lockin.ui.theme.Chocopie
import com.example.lockin.ui.theme.CreamLight
import com.example.lockin.ui.theme.LockInTheme
import com.example.lockin.ui.theme.Track

class AdminStudyActivity : ComponentActivity() {

    private val viewModel: AdminStudyViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockInTheme {
                val context = LocalContext.current

                LaunchedEffect(viewModel.message) {
                    viewModel.message?.takeUnless { "Permission denied" in it }?.let {
                        Toast.makeText(context, it, Toast.LENGTH_LONG).show()
                        viewModel.clearMessage()
                    }
                }

                AdminStudyActivityBody(
                    stats = viewModel.stats,
                    selectedTab = viewModel.selectedTab,
                    onTabChange = { viewModel.selectedTab = it },
                    onBack = { finish() },
                    onReport = {
                        val share = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_TEXT, viewModel.report())
                        }
                        startActivity(Intent.createChooser(share, "Share report"))
                    }
                )
            }
        }
    }
}

@Composable
fun AdminStudyActivityBody(
    stats: AdminStatsModel,
    selectedTab: String = "Week",
    onTabChange: (String) -> Unit = {},
    onBack: () -> Unit = {},
    onReport: () -> Unit = {}
) {
    var selectedNav by remember { mutableStateOf("Home") }

    CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides Dp.Unspecified) {

        Box(modifier = Modifier.fillMaxSize().background(color = CreamLight)) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp)
            ) {
                Spacer(modifier = Modifier.height(48.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.size(42.dp).border(1.dp, CardBorder, CircleShape),
                        colors = IconButtonDefaults.iconButtonColors(
                            containerColor = Color.White,
                            contentColor = Chocopie
                        )
                    ) {
                        Icon(
                            painterResource(id = R.drawable.baseline_arrow_back_ios_24),
                            contentDescription = "Back",
                            modifier = Modifier.size(18.dp).padding(start = 4.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                        Text("ADMIN", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = Chocopie)
                        Text("Study activity", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Chocopie)
                    }
                    IconButton(
                        onClick = onReport,
                        modifier = Modifier.size(42.dp),
                        colors = IconButtonDefaults.iconButtonColors(
                            containerColor = Butter,
                            contentColor = Chocopie
                        )
                    ) {
                        Icon(
                            painterResource(id = R.drawable.outline_description_24),
                            contentDescription = "Report",
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
                        .clip(RoundedCornerShape(24.dp)).background(Color.White)
                        .border(1.dp, CardBorder, RoundedCornerShape(24.dp))
                        .padding(4.dp)
                ) {
                    listOf("Week", "Month", "All time").forEach { tab ->
                        val selected = tab == selectedTab
                        TextButton(
                            onClick = { onTabChange(tab) },
                            modifier = Modifier.weight(1f).height(34.dp),
                            shape = RoundedCornerShape(17.dp),
                            contentPadding = PaddingValues(0.dp),
                            colors = ButtonDefaults.textButtonColors(
                                containerColor = if (selected) Chocopie else Color.Transparent,
                                contentColor = if (selected) Color.White else Chocopie
                            )
                        ) {
                            Text(tab, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    StatCard(stats.studyHours, "Study hours", Butter, Modifier.weight(1f))
                    StatCard("${stats.activeToday}", "Active today", Color.White, Modifier.weight(1f))
                    StatCard("${stats.engagement}%", "Engagement", Blue, Modifier.weight(1f))
                }

                SectionCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("HOURS STUDIED PER DAY", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Chocopie)
                        stats.weekChange?.let { change ->
                            Box(
                                modifier = Modifier.clip(RoundedCornerShape(12.dp)).background(Butter)
                                    .padding(horizontal = 10.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    "${if (change >= 0) "+" else ""}$change% vs last week",
                                    fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Chocopie
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                        verticalAlignment = Alignment.Bottom
                    ) {
                        val most = stats.dayMinutes.max().coerceAtLeast(1)
                        listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun").forEachIndexed { index, day ->
                            DayBar(
                                day,
                                (stats.dayMinutes[index] * 64 / most).toInt().coerceAtLeast(4),
                                index == stats.todayIndex,
                                Modifier.weight(1f),
                                if (day == "Sat") Butter else Blue
                            )
                        }
                    }
                }

                SectionCard {
                    Text("MOST STUDIED SUBJECTS", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Chocopie)
                    if (stats.topSubjects.isEmpty()) {
                        Text("Waiting for study sessions", fontSize = 13.sp, color = Chocopie, modifier = Modifier.padding(top = 12.dp))
                    }
                    stats.topSubjects.forEachIndexed { index, subject ->
                        SubjectProgress(subject.name, subject.percent, listOf(Chocopie, Blue, Butter)[index])
                    }
                }

                SectionCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("MOST ACTIVE USERS", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Chocopie)
                        Text("Top streaks", fontSize = 11.sp, color = Chocopie)
                    }
                    if (stats.topUsers.isEmpty()) {
                        Text("Waiting for users", fontSize = 13.sp, color = Chocopie, modifier = Modifier.padding(top = 12.dp))
                    }
                    stats.topUsers.forEachIndexed { index, user ->
                        val initials = user.name.split(" ").filter { it.isNotBlank() }
                            .take(2).joinToString("") { it.take(1).uppercase() }
                        UserRow(
                            initials, user.name, "${user.streak}d streak", user.hours,
                            listOf(Butter, Blue, Chocopie)[index],
                            if (index == 2) Color.White else Chocopie,
                            listOf(Blue, Butter, Track)[index]
                        )
                    }
                }

                ElevatedButton(
                    onClick = onReport,
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp).height(50.dp),
                    shape = RoundedCornerShape(25.dp),
                    colors = ButtonDefaults.elevatedButtonColors(
                        containerColor = Chocopie,
                        contentColor = Color.White
                    )
                ) {
                    Icon(
                        painterResource(id = R.drawable.outline_analytics_24),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Text("Generate Activity Report", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(start = 8.dp))
                }

                Spacer(modifier = Modifier.height(100.dp))
            }

            Row(
                modifier = Modifier.align(Alignment.BottomCenter)
                    .padding(start = 16.dp, end = 16.dp, bottom = 32.dp)
                    .fillMaxWidth().height(54.dp)
                    .clip(RoundedCornerShape(27.dp)).background(Chocopie)
                    .padding(horizontal = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                NavItem(R.drawable.outline_home_24, "Home", selectedNav == "Home") { selectedNav = "Home" }
                NavItem(R.drawable.outline_group_24, "Users", selectedNav == "Users") { selectedNav = "Users" }
                NavItem(R.drawable.outline_layers_24, "Content", selectedNav == "Content") { selectedNav = "Content" }
                NavItem(R.drawable.outline_notifications_24, "Alerts", selectedNav == "Alerts") { selectedNav = "Alerts" }
            }
        }
    }
}

@Composable
fun SectionCard(content: @Composable () -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
            .clip(RoundedCornerShape(16.dp)).background(Color.White)
            .border(1.dp, CardBorder, RoundedCornerShape(16.dp))
            .padding(14.dp)
    ) {
        content()
    }
}

@Composable
fun StatCard(value: String, label: String, bgColor: Color, modifier: Modifier) {
    Column(
        modifier = modifier.clip(RoundedCornerShape(14.dp)).background(bgColor)
            .border(1.dp, CardBorder, RoundedCornerShape(14.dp))
            .padding(12.dp)
    ) {
        Text(value, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Chocopie)
        Text(label, fontSize = 11.sp, color = Chocopie)
    }
}

@Composable
fun DayBar(day: String, barHeight: Int, highlighted: Boolean, modifier: Modifier, barColor: Color = Blue) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier.width(22.dp).height(barHeight.dp)
                .clip(RoundedCornerShape(11.dp))
                .background(if (highlighted) Chocopie else barColor)
        )
        Text(
            day,
            fontSize = 11.sp,
            fontWeight = if (highlighted) FontWeight.Bold else FontWeight.Normal,
            color = if (highlighted) Chocopie else Chocopie,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

@Composable
fun SubjectProgress(subject: String, percent: Int, barColor: Color) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(subject, fontSize = 13.sp, color = Chocopie)
        Text("$percent%", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Chocopie)
    }
    Box(
        modifier = Modifier.fillMaxWidth().padding(top = 6.dp).height(7.dp)
            .clip(RoundedCornerShape(4.dp)).background(Track)
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(percent / 100f).height(7.dp)
                .clip(RoundedCornerShape(4.dp)).background(barColor)
        )
    }
}

@Composable
fun UserRow(
    initials: String,
    name: String,
    streak: String,
    hours: String,
    avatarColor: Color,
    initialsColor: Color,
    badgeColor: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(34.dp).clip(CircleShape).background(avatarColor),
            contentAlignment = Alignment.Center
        ) {
            Text(initials, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = initialsColor)
        }
        Column(modifier = Modifier.weight(1f).padding(start = 10.dp)) {
            Text(name, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = Chocopie)
            Text(streak, fontSize = 11.sp, color = Chocopie)
        }
        Box(
            modifier = Modifier.clip(RoundedCornerShape(12.dp)).background(badgeColor)
                .padding(horizontal = 10.dp, vertical = 3.dp)
        ) {
            Text(hours, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Chocopie)
        }
    }
}

@Composable
fun NavItem(icon: Int, label: String, selected: Boolean, onClick: () -> Unit) {
    TextButton(
        onClick = onClick,
        shape = RoundedCornerShape(21.dp),
        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
        colors = ButtonDefaults.textButtonColors(
            containerColor = if (selected) Butter else Color.Transparent,
            contentColor = if (selected) Chocopie else Color.White
        )
    ) {
        Icon(painterResource(id = icon), contentDescription = null, modifier = Modifier.size(18.dp))
        Text(label, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(start = 4.dp))
    }
}

@Preview
@Composable
fun AdminStudyActivityPreview() {
    LockInTheme {
        AdminStudyActivityBody(AdminStatsModel())
    }
}