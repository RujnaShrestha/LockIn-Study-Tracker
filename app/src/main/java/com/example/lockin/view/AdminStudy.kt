package com.example.lockin.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockInTheme {
                AdminStudyActivityBody(
                    onBack = { finish() },
                    onReport = { }
                )
            }
        }
    }
}

@Composable
fun AdminStudyActivityBody(
    onBack: () -> Unit = {},
    onReport: () -> Unit = {}
) {
    var selectedTab by remember { mutableStateOf("Week") }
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
                            onClick = { selectedTab = tab },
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
                    StatCard("550h", "Study hours", Butter, Modifier.weight(1f))
                    StatCard("12", "Active today", Color.White, Modifier.weight(1f))
                    StatCard("43%", "Engagement", Blue, Modifier.weight(1f))
                }

                SectionCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("HOURS STUDIED PER DAY", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Chocopie)
                        Box(
                            modifier = Modifier.clip(RoundedCornerShape(12.dp)).background(Butter)
                                .padding(horizontal = 10.dp, vertical = 3.dp)
                        ) {
                            Text("+18% vs last week", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Chocopie)
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                        verticalAlignment = Alignment.Bottom
                    ) {
                        DayBar("Mon", 40, false, Modifier.weight(1f))
                        DayBar("Tue", 54, false, Modifier.weight(1f))
                        DayBar("Wed", 34, false, Modifier.weight(1f))
                        DayBar("Thu", 64, true, Modifier.weight(1f))
                        DayBar("Fri", 61, false, Modifier.weight(1f))
                        DayBar("Sat", 46, false, Modifier.weight(1f), Butter)
                        DayBar("Sun", 36, false, Modifier.weight(1f))
                    }
                }

                SectionCard {
                    Text("MOST STUDIED SUBJECTS", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Chocopie)
                    SubjectProgress("Mathematics", 35, Chocopie)
                    SubjectProgress("Physics", 28, Blue)
                    SubjectProgress("Chemistry", 19, Butter)
                }

                SectionCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("MOST ACTIVE USERS", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Chocopie)
                        Text("Top streaks", fontSize = 11.sp, color = Chocopie)
                    }
                    UserRow("AK", "Aisha Khan", "14d streak", "34h", Butter, Chocopie, Blue)
                    UserRow("LM", "Liam Mercer", "11d streak", "29h", Blue, Chocopie, Butter)
                    UserRow("SC", "Sofia Chen", "9d streak", "26h", Chocopie, Color.White, Track)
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
    AdminStudyActivityBody()
}