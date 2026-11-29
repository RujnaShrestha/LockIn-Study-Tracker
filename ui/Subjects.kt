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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.lockin.ui.theme.Cream
import com.example.lockin.ui.theme.LockInTheme

class Subjects : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
           SubjectBody()
        }
    }
}

@Composable
fun SubjectBody() {
    Column(modifier = Modifier.fillMaxSize().background(color = Cream)) {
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
                "Subjects",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.weight(1f).padding(start = 14.dp)
            )
            Icon(
                painterResource(id = R.drawable.baseline_add_circle_24),
                contentDescription = "Add",
                modifier = Modifier.size(48.dp).padding(end = 5.dp)
            )
        }
        Text(
            "Add, edit, reorder and delete your subjects.",
            fontSize = 15.sp,
            color = Color.Gray,
            modifier = Modifier.padding(start = 20.dp, bottom = 12.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 25.dp, vertical = 5.dp)
        ) {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.height(62.dp).weight(1f)
            ) {

                Row(modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(painterResource(id = R.drawable.baseline_drag_indicator_24), contentDescription = "Reorder", tint = Color.Gray)
                    Box(modifier = Modifier.padding(start = 6.dp).size(40.dp).clip(shape = CircleShape).background(color = Color(0xFFF28B82)))
                    Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) { // weight pushes icons to the right
                        Text("Calculus", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                        Text("18h 20m total", fontSize = 12.sp, color = Color.Gray)
                    }
                    Icon(painterResource(id = R.drawable.outline_edit_24), contentDescription = "Edit", tint = Color.Gray, modifier = Modifier.size(20.dp))
                    Icon(painterResource(id = R.drawable.baseline_delete_outline_24), contentDescription = "Delete", tint = Color.Red, modifier = Modifier.padding(start = 12.dp).size(20.dp))
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 25.dp, vertical = 5.dp)
        ) {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.height(62.dp).weight(1f)
            ) {
                Row(modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(painterResource(id = R.drawable.baseline_drag_indicator_24), contentDescription = "Reorder", tint = Color.Gray)
                    Box(modifier = Modifier.padding(start = 6.dp).size(40.dp).clip(shape = CircleShape).background(color = Color(0xFFA8C17E)))
                    Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                        Text("Biology", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                        Text("12h 05m total", fontSize = 12.sp, color = Color.Gray)
                    }
                    Icon(painterResource(id = R.drawable.outline_edit_24), contentDescription = "Edit", tint = Color.Gray, modifier = Modifier.size(20.dp))
                    Icon(painterResource(id = R.drawable.baseline_delete_outline_24), contentDescription = "Delete", tint = Color.Red, modifier = Modifier.padding(start = 12.dp).size(20.dp))
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 25.dp, vertical = 5.dp)
        ) {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.height(62.dp).weight(1f)
            ) {
                Row(modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(painterResource(id = R.drawable.baseline_drag_indicator_24), contentDescription = "Reorder", tint = Color.Gray)
                    Box(modifier = Modifier.padding(start = 6.dp).size(40.dp).clip(shape = CircleShape).background(color = Color(0xFFB9C9F0)))
                    Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                        Text("History", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                        Text("9h 40m total", fontSize = 12.sp, color = Color.Gray)
                    }
                    Icon(painterResource(id = R.drawable.outline_edit_24), contentDescription = "Edit",tint = Color.Gray, modifier = Modifier.size(20.dp))
                    Icon(painterResource(id = R.drawable.baseline_delete_outline_24), contentDescription = "Delete", tint = Color.Red, modifier = Modifier.padding(start = 12.dp).size(20.dp))
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 25.dp, vertical = 5.dp)
        ) {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.height(62.dp).weight(1f)
            ) {
                Row(modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(painterResource(id = R.drawable.baseline_drag_indicator_24), contentDescription = "Reorder", tint = Color.Gray)
                    Box(modifier = Modifier.padding(start = 6.dp).size(40.dp).clip(shape = CircleShape).background(color = Color(0xFFF4B8DA)))
                    Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                        Text("Literature", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                        Text("6h 15m total", fontSize = 12.sp, color = Color.Gray)
                    }
                    Icon(painterResource(id = R.drawable.outline_edit_24), contentDescription = "Edit",tint = Color.Gray, modifier = Modifier.size(20.dp))
                    Icon(painterResource(id = R.drawable.baseline_delete_outline_24), contentDescription = "Delete", tint = Color.Red, modifier = Modifier.padding(start = 12.dp).size(20.dp))
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 25.dp, vertical = 5.dp)
        ) {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.height(62.dp).weight(1f)
            ) {
                Row(modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(painterResource(id = R.drawable.baseline_drag_indicator_24), contentDescription = "Reorder", tint = Color.Gray)
                    Box(modifier = Modifier.padding(start = 6.dp).size(40.dp).clip(shape = CircleShape).background(color = Color(0xFFFAD7BD)))
                    Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                        Text("Physics", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                        Text("4h 30m total", fontSize = 12.sp, color = Color.Gray)
                    }
                    Icon(painterResource(id = R.drawable.outline_edit_24), contentDescription = "Edit",tint = Color.Gray, modifier = Modifier.size(20.dp))
                    Icon(painterResource(id = R.drawable.baseline_delete_outline_24), contentDescription = "Delete", tint = Color.Red, modifier = Modifier.padding(start = 12.dp).size(20.dp))
                }
            }
        }

        Column(
            modifier = Modifier.fillMaxWidth().padding(top = 6.dp, start = 25.dp, end = 25.dp)
                .clip(shape = RoundedCornerShape(20.dp)).background(color = Color.White)
                .border(1.5.dp, Color.Black, RoundedCornerShape(20.dp)).padding(all = 14.dp)
        ) {
            Text("New subject", fontSize = 15.sp, fontWeight = FontWeight.Bold)

            Box(
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
                    .clip(shape = RoundedCornerShape(12.dp)).background(color = Color(0xFFECECF3))
                    .padding(all = 14.dp)
            ) {
                Text("Subject name (must be unique)", fontSize = 14.sp, color = Color.Gray)
            }
            Row(modifier = Modifier.fillMaxWidth().padding(vertical = 14.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Box(modifier = Modifier.size(34.dp).clip(shape = CircleShape).background(color = Color(0xFFF28B82)).border(2.dp, Color.Black, CircleShape))
                Box(modifier = Modifier.size(34.dp).clip(shape = CircleShape).background(color = Color(0xFFA8C17E)))
                Box(modifier = Modifier.size(34.dp).clip(shape = CircleShape).background(color = Color(0xFFB9C9F0)))
                Box(modifier = Modifier.size(34.dp).clip(shape = CircleShape).background(color = Color(0xFFF4B8DA)))
                Box(modifier = Modifier.size(34.dp).clip(shape = CircleShape).background(color = Color(0xFFFAD7BD)))
                Box(modifier = Modifier.size(34.dp).clip(shape = CircleShape).background(color = Color(0xFFF9D66B)))
                Box(modifier = Modifier.size(34.dp).clip(shape = CircleShape).background(color = Color(0xFFB4E5D8)))
            }
            Row(modifier = Modifier.fillMaxWidth().height(52.dp).clip(shape = RoundedCornerShape(26.dp)).background(color = Color.Black), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                Icon(painterResource(id = R.drawable.baseline_add_24), contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                Text("Add subject", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(start = 8.dp))
            }
        }
    }
}
@Preview
@Composable
fun SubjectsPreview(){
    SubjectBody()
}