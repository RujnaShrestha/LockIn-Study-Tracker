package com.example.lockin.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.lockin.R
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.unit.sp
import com.example.lockin.ui.theme.Blue
import com.example.lockin.ui.theme.Butter
import com.example.lockin.ui.theme.CardBorder
import com.example.lockin.ui.theme.Chocopie
import com.example.lockin.ui.theme.CreamLight
import com.example.lockin.ui.theme.LockInTheme

class SessionHistory : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockInTheme {
                SessionHistoryBody(onBack = { finish() })
            }
        }
    }
}

@Composable
fun SessionHistoryBody(
    onBack: () -> Unit = {},
    onFilter: () -> Unit = {}
) {
    var selectedFilter by remember { mutableStateOf("All subjects") }

    CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides Dp.Unspecified) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = CreamLight)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(48.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 10.dp)
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.size(50.dp).border(1.dp, CardBorder, CircleShape),
                    colors = IconButtonDefaults.iconButtonColors(containerColor = Color.White, contentColor = Chocopie)
                ) {
                    Icon(
                        painterResource(id = R.drawable.baseline_arrow_back_ios_24),
                        contentDescription = "Back",
                        modifier = Modifier.size(23.dp).padding(start = 4.dp)
                    )
                }
                Text(
                    "Session History",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = Chocopie,
                    modifier = Modifier.weight(1f).padding(start = 14.dp)
                )
                IconButton(
                    onClick = onFilter,
                    modifier = Modifier.size(48.dp).border(1.dp, CardBorder, CircleShape),
                    colors = IconButtonDefaults.iconButtonColors(containerColor = Color.White, contentColor = Chocopie)
                ) {
                    Icon(
                        painterResource(id = R.drawable.baseline_filter_list_24),
                        contentDescription = "Filter",
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 6.dp)) {
                listOf("All subjects", "This week").forEach { label ->
                    val selected = label == selectedFilter
                    TextButton(
                        onClick = { selectedFilter = label },
                        modifier = Modifier.padding(end = 8.dp).height(34.dp)
                            .border(1.dp, if (selected) Chocopie else CardBorder, RoundedCornerShape(20.dp)),
                        shape = RoundedCornerShape(20.dp),
                        contentPadding = PaddingValues(horizontal = 14.dp),
                        colors = ButtonDefaults.textButtonColors(
                            containerColor = if (selected) Chocopie else Color.White,
                            contentColor = if (selected) Color.White else Chocopie
                        )
                    ) {
                        Text(label, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                    }
                }
                TextButton(
                    onClick = { selectedFilter = "All subjects" },
                    modifier = Modifier.height(34.dp),
                    shape = RoundedCornerShape(20.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp),
                    colors = ButtonDefaults.textButtonColors(containerColor = Butter, contentColor = Chocopie)
                ) {
                    Text("Clear", fontSize = 13.sp, fontWeight = FontWeight.Medium)
                }
            }

            DayLabel("Today · Sun 1 Nov", 12.dp)
            SessionCard {
                SessionEntry("Calculus", "09:00 – 10:30", "1h 30m", Chocopie, Modifier.padding(bottom = 18.dp))
                SessionEntry("Biology", "11:15 – 12:10", "55m", Butter)
            }

            DayLabel("Yesterday · Sat 31 Oct", 16.dp)
            SessionCard {
                SessionEntry("History", "16:00 – 17:20", "1h 20m", Blue, Modifier.padding(bottom = 18.dp))
                SessionEntry("Literature", "19:00 – 19:45", "45m", Chocopie)
            }

            DayLabel("Fri 30 Oct", 16.dp)
            SessionCard {
                SessionEntry("Physics", "10:00 – 12:00", "2h 00m", Butter)
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun DayLabel(text: String, top: Dp) {
    Text(
        text,
        fontSize = 13.sp,
        color = Chocopie,
        modifier = Modifier.padding(start = 20.dp, top = top, bottom = 8.dp)
    )
}

@Composable
fun SessionCard(content: @Composable () -> Unit) {
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, CardBorder),
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)
    ) {
        Column(modifier = Modifier.padding(all = 16.dp)) {
            content()
        }
    }
}

@Composable
fun SessionEntry(
    subject: String,
    time: String,
    duration: String,
    barColor: Color,
    modifier: Modifier = Modifier
) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = modifier) {
        Spacer(
            modifier = Modifier.width(4.dp).height(34.dp)
                .clip(RoundedCornerShape(2.dp)).background(barColor)
        )
        Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
            Text(subject, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Chocopie)
            Text(time, fontSize = 12.sp, color = Chocopie)
        }
        Text(duration, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Chocopie)
    }
}

@Preview
@Composable
fun SessionHistoryPreview() {
    SessionHistoryBody()
}