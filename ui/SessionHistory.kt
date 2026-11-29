package com.example.lockin

import android.graphics.Typeface
import android.os.Bundle
import android.widget.TextClock
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.lockin.ui.theme.Cream
import com.example.lockin.ui.theme.GreyBack
import com.example.lockin.ui.theme.LockInTheme

class SessionHistory : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SessionHistoryBody()
        }
    }
}

@Composable
fun SessionHistoryBody() {
    Column(modifier = Modifier.fillMaxSize().background(color = GreyBack)) {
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
                "Session History",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.weight(1f).padding(start = 14.dp)
            )
            Box(
                modifier = Modifier.size(48.dp).clip(shape = CircleShape)
                    .background(color = Color.White),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painterResource(id = R.drawable.baseline_filter_list_24),
                    contentDescription = "filter",
                    modifier = Modifier.size(35.dp).padding(end = 4.dp)
                )
            }
        }
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 6.dp)) {

            Box(modifier = Modifier.clip(shape = RoundedCornerShape(20.dp)).background(color = Color.Black).padding(horizontal = 14.dp, vertical = 8.dp)) {
                Text("All subjects", fontSize = 13.sp, color = Color.White, fontWeight = FontWeight.Medium)
            }

            Box(modifier = Modifier.padding(start = 8.dp).clip(shape = RoundedCornerShape(20.dp)).background(color = Color.White).padding(horizontal = 14.dp, vertical = 8.dp)) {
                Text("This week", fontSize = 13.sp, color = Color.Black, fontWeight = FontWeight.Medium)
            }
            Box(modifier = Modifier.padding(start = 8.dp).clip(shape = RoundedCornerShape(20.dp)).border(1.dp, Color.LightGray, RoundedCornerShape(20.dp)).padding(horizontal = 14.dp, vertical = 8.dp)) {
                Text("Clear", fontSize = 13.sp, color = Color.Gray)
            }
        }

        Text("Today · Sun 1 Nov", fontSize = 13.sp, color = Color.Gray, modifier = Modifier.padding(start = 20.dp, top = 12.dp, bottom = 8.dp))
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)
        ) {
            Column(modifier = Modifier.padding(all = 16.dp)) {

                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 18.dp)) {
                    Box(modifier = Modifier.width(4.dp).height(34.dp).clip(shape = RoundedCornerShape(2.dp)).background(color = Color(0xFFF28B82)))
                    Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) { // weight pushes duration to the right
                        Text("Calculus", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                        Text("09:00 – 10:30", fontSize = 12.sp, color = Color.Gray)
                    }
                    Text("1h 30m", fontSize = 15.sp, fontWeight = FontWeight.Bold)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.width(4.dp).height(34.dp).clip(shape = RoundedCornerShape(2.dp)).background(color = Color(0xFFA8C17E)))
                    Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                        Text("Biology", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                        Text("11:15 – 12:10", fontSize = 12.sp, color = Color.Gray)
                    }
                    Text("55m", fontSize = 15.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Text("Yesterday · Sat 31 Oct", fontSize = 13.sp, color = Color.Gray, modifier = Modifier.padding(start = 20.dp, top = 16.dp, bottom = 8.dp))
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)
        ) {
            Column(modifier = Modifier.padding(all = 16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 18.dp)) {
                    Box(modifier = Modifier.width(4.dp).height(34.dp).clip(shape = RoundedCornerShape(2.dp)).background(color = Color(0xFFB9C9F0)))
                    Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                        Text("History", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                        Text("16:00 – 17:20", fontSize = 12.sp, color = Color.Gray)
                    }
                    Text("1h 20m", fontSize = 15.sp, fontWeight = FontWeight.Bold)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.width(4.dp).height(34.dp).clip(shape = RoundedCornerShape(2.dp)).background(color = Color(0xFFF4B8DA)))
                    Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                        Text("Literature", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                        Text("19:00 – 19:45", fontSize = 12.sp, color = Color.Gray)
                    }
                    Text("45m", fontSize = 15.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Text("Fri 30 Oct", fontSize = 13.sp, color = Color.Gray, modifier = Modifier.padding(start = 20.dp, top = 16.dp, bottom = 8.dp))
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)
        ) {
            Column(modifier = Modifier.padding(all = 16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.width(4.dp).height(34.dp).clip(shape = RoundedCornerShape(2.dp)).background(color = Color(0xFFFAD7BD)))
                    Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                        Text("Physics", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                        Text("10:00 – 12:00", fontSize = 12.sp, color = Color.Gray)
                    }
                    Text("2h 00m", fontSize = 15.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
@Preview
@Composable
fun SessionHistoryPreview(){
    SessionHistoryBody()
}