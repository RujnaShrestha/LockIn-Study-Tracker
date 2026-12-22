package com.example.lockin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.Text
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
import com.example.lockin.ui.theme.Blush
import com.example.lockin.ui.theme.Butter
import com.example.lockin.ui.theme.CardBorder
import com.example.lockin.ui.theme.Chocopie
import com.example.lockin.ui.theme.CreamLight
import com.example.lockin.ui.theme.LockInTheme
import com.example.lockin.ui.theme.SkyLight
import com.example.lockin.ui.theme.Track

class Subjects : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockInTheme {
                SubjectBody(onBack = { finish() })
            }
        }
    }
}

@Composable
fun SubjectBody(
    onBack: () -> Unit = {},
    onAdd: () -> Unit = {},
    onEdit: (String) -> Unit = {},
    onDelete: (String) -> Unit = {}
) {
    val pickerColors = listOf(Chocopie, Butter, Blue, SkyLight, Track)
    var selectedColor by remember { mutableStateOf(Chocopie) }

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
                    "Subjects",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = Chocopie,
                    modifier = Modifier.weight(1f).padding(start = 14.dp)
                )
                IconButton(
                    onClick = onAdd,
                    modifier = Modifier.size(48.dp),
                    colors = IconButtonDefaults.iconButtonColors(containerColor = Chocopie, contentColor = Color.White)
                ) {
                    Icon(
                        painterResource(id = R.drawable.baseline_add_24),
                        contentDescription = "Add",
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
            Text(
                "Add, edit, reorder and delete your subjects.",
                fontSize = 15.sp,
                color = Chocopie,
                modifier = Modifier.padding(start = 20.dp, bottom = 12.dp)
            )

            SubjectRow("C", "Calculus", "18h 20m total", Chocopie, Color.White, onEdit, onDelete)
            SubjectRow("B", "Biology", "12h 05m total", Butter, Chocopie, onEdit, onDelete)
            SubjectRow("H", "History", "9h 40m total", Blue, Chocopie, onEdit, onDelete)
            SubjectRow("L", "Literature", "6h 15m total", SkyLight, Chocopie, onEdit, onDelete)
            SubjectRow("P", "Physics", "4h 30m total", Track, Chocopie, onEdit, onDelete)

            Column(
                modifier = Modifier.fillMaxWidth().padding(top = 6.dp, start = 25.dp, end = 25.dp, bottom = 24.dp)
                    .clip(shape = RoundedCornerShape(20.dp)).background(color = Color.White)
                    .border(1.5.dp, Chocopie, RoundedCornerShape(20.dp)).padding(all = 14.dp)
            ) {
                Text("New subject", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Chocopie)

                Box(
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
                        .clip(shape = RoundedCornerShape(12.dp)).background(color = Blush)
                        .padding(all = 14.dp)
                ) {
                    Text("Subject name (must be unique)", fontSize = 14.sp, color = Chocopie)
                }
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    pickerColors.forEach { c ->
                        IconButton(
                            onClick = { selectedColor = c },
                            modifier = Modifier.size(34.dp).clip(CircleShape).background(c)
                                .border(if (c == selectedColor) 2.dp else 0.dp, Chocopie, CircleShape)
                        ) {}
                    }
                }
                ElevatedButton(
                    onClick = onAdd,
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(26.dp),
                    colors = ButtonDefaults.elevatedButtonColors(containerColor = Chocopie, contentColor = Color.White)
                ) {
                    Icon(painterResource(id = R.drawable.baseline_add_24), contentDescription = null, modifier = Modifier.size(20.dp))
                    Text("Add subject", fontSize = 16.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(start = 8.dp))
                }
            }
        }
    }
}

@Composable
fun SubjectRow(
    initial: String,
    name: String,
    total: String,
    avatarColor: Color,
    initialColor: Color,
    onEdit: (String) -> Unit,
    onDelete: (String) -> Unit
) {
    Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 25.dp, vertical = 5.dp)) {
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, CardBorder),
            modifier = Modifier.height(62.dp).weight(1f)
        ) {
            Row(
                modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painterResource(id = R.drawable.baseline_drag_indicator_24),
                    contentDescription = "Reorder",
                    tint = Chocopie
                )
                Box(
                    modifier = Modifier.padding(start = 6.dp).size(40.dp).clip(CircleShape).background(avatarColor),
                    contentAlignment = Alignment.Center
                ) {
                    Text(initial, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = initialColor)
                }
                Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                    Text(name, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Chocopie)
                    Text(total, fontSize = 12.sp, color = Chocopie)
                }
                IconButton(onClick = { onEdit(name) }, modifier = Modifier.size(32.dp)) {
                    Icon(
                        painterResource(id = R.drawable.outline_edit_24),
                        contentDescription = "Edit",
                        tint = Chocopie,
                        modifier = Modifier.size(20.dp)
                    )
                }
                IconButton(onClick = { onDelete(name) }, modifier = Modifier.size(32.dp)) {
                    Icon(
                        painterResource(id = R.drawable.baseline_delete_outline_24),
                        contentDescription = "Delete",
                        tint = Chocopie,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun SubjectsPreview() {
    SubjectBody()
}