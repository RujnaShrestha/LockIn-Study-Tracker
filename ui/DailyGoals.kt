package com.example.lockin

import android.graphics.Typeface
import android.os.Bundle
import android.widget.TextClock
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.lockin.ui.theme.Green
import com.example.lockin.ui.theme.LockInTheme
import com.example.lockin.ui.theme.Mint

class DailyGoals : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockInTheme {
                DailyGoalsBody()
            }
        }
    }
}

@Composable
fun DailyGoalsBody() {
    Column(modifier = Modifier.fillMaxSize().background(color = Mint)) {
        Spacer(modifier = Modifier.height(48.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 10.dp,)
        ) {
            Box(
                modifier = Modifier.size(50.dp).clip(shape = CircleShape)
                    .background(color = Color.White),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    painterResource(id = R.drawable.baseline_arrow_back_ios_24),
                    contentDescription = "Back",
                    modifier = Modifier.size(23.dp).padding(start = 4.dp)
                )
            }
            Text(
                "Daily Goals",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.weight(1f).padding(start = 14.dp)
            )
        }

        Text(
            "Pick a daily study target to stay motivated.",
            fontSize = 15.sp,
            color = Color.DarkGray,
            modifier = Modifier.padding(start = 20.dp, bottom = 12.dp)
        )

        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(modifier = Modifier.weight(1f).height(46.dp).clip(shape = RoundedCornerShape(20.dp)).background(color = Color.White), contentAlignment = Alignment.Center) {
                Text("2 hrs", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Color.Black)
            }
            Box(modifier = Modifier.weight(1f).height(46.dp).clip(shape = RoundedCornerShape(20.dp)).background(color = Color.Black), contentAlignment = Alignment.Center) {
                Text("4 hrs", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
            }
            Box(modifier = Modifier.weight(1f).height(46.dp).clip(shape = RoundedCornerShape(20.dp)).background(color = Color.White), contentAlignment = Alignment.Center) {
                Text("6 hrs", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Color.Black)
            }
            Box(modifier = Modifier.weight(1f).height(46.dp).clip(shape = RoundedCornerShape(20.dp)).background(color = Color.White), contentAlignment = Alignment.Center) {
                Text("Custom", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Color.Black)
            }
        }

        Card(
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 16.dp)
        ) {
            Column(modifier = Modifier.fillMaxWidth().padding(vertical = 24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Box(contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(
                        progress = { 0.67f },
                        modifier = Modifier.size(190.dp),
                        color = Color.Black,
                        trackColor = Color(0xFFEDECF6),
                        strokeWidth = 22.dp,
                        strokeCap = StrokeCap.Butt
                    )
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("2h 40m", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                        Text("of 4h", fontSize = 12.sp, color = Color.Gray)
                    }
                }
                Text("1h 20m left to reach today's goal", fontSize = 14.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(top = 20.dp))
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 14.dp)
                .clip(shape = RoundedCornerShape(20.dp)).background(color = Green).padding(all = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(modifier = Modifier.size(40.dp).clip(shape = CircleShape).background(color = Color.White), contentAlignment = Alignment.Center) {
                Icon(painterResource(id = R.drawable.baseline_emoji_events_24), contentDescription = "Trophy", modifier = Modifier.size(22.dp))
            }
            Column(modifier = Modifier.padding(start = 12.dp)) {
                Text("Goal reached!", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                Text("Shown automatically once you hit 4h today.", fontSize = 12.sp, color = Color.DarkGray)
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 14.dp).height(54.dp)
                .clip(shape = RoundedCornerShape(27.dp)).background(color = Color.Black),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(painterResource(id = R.drawable.baseline_track_changes_24), contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
            Text("Save goal", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(start = 8.dp))
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.align(Alignment.CenterHorizontally)
                .padding(bottom = 16.dp)
                .clip(shape = RoundedCornerShape(30.dp)).background(color = Color.White).padding(all = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Box(modifier = Modifier.size(44.dp).clip(shape = CircleShape).background(color = Color(0xFFD9D3F7)), contentAlignment = Alignment.Center) {
                Icon(painterResource(id = R.drawable.baseline_home_24), contentDescription = "Home", modifier = Modifier.size(22.dp))
            }
            Box(modifier = Modifier.size(44.dp), contentAlignment = Alignment.Center) {
                Icon(painterResource(id = R.drawable.baseline_access_time_24), contentDescription = "Timer", tint = Color.Gray, modifier = Modifier.size(22.dp))
            }
            Box(modifier = Modifier.size(44.dp), contentAlignment = Alignment.Center) {
                Icon(painterResource(id = R.drawable.outline_check_box_24), contentDescription = "Tasks", tint = Color.Gray, modifier = Modifier.size(22.dp))
            }
            Box(modifier = Modifier.size(44.dp), contentAlignment = Alignment.Center) {
                Icon(painterResource(id = R.drawable.baseline_bar_chart_24), contentDescription = "Stats", tint = Color.Gray, modifier = Modifier.size(22.dp))
            }
            Box(modifier = Modifier.size(44.dp), contentAlignment = Alignment.Center) {
                Icon(painterResource(id = R.drawable.baseline_grid_view_24), contentDescription = "More", tint = Color.Gray, modifier = Modifier.size(22.dp))
            }
        }
    }
}

@Preview
@Composable
fun DailyGoalsPreview(){
    DailyGoalsBody()
}