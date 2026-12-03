package com.example.lockin_safalta

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth


import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lockin_safalta.ui.theme.LockinsafaltaTheme

private val MotBackground = Color(0xFFF6F6FB)
private val MotYellow = Color(0xFFF9D56E)
private val MotPink = Color(0xFFFAC9E0)
private val MotGrayChip = Color(0xFFE9E9F0)
private val MotGreen = Color(0xFF3DBA5D)
private val MotInk = Color(0xFF111111)
private val MotHint = Color(0xFF6B6B76)

private data class MotAffirmation(
    val tag: String,
    val source: String,
    val quote: String,
    val category: String,
    val tagColor: Color
)

class MotivationAndFocusPage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockinsafaltaTheme {
                MotivationAndFocusScreen()
            }
        }
    }
}

@Composable
fun MotivationAndFocusScreen(modifier: Modifier = Modifier) {
    var selectedFilter by remember { mutableStateOf("All") }
    var search by remember { mutableStateOf("") }
    var newText by remember { mutableStateOf("") }

    val affirmations = remember {
        listOf(
            MotAffirmation(
                "Focus", "LockIn Daily",
                "Your future self will thank you for studying today.",
                "Daily", MotGrayChip
            ),
            MotAffirmation(
                "Mindset", "Self-Growth",
                "Progress, not perfection.",
                "Daily", MotYellow
            ),
            MotAffirmation(
                "Wellness", "Mindful Break",
                "Rest is part of the plan \u2014 take a short break.",
                "Rest", MotPink
            ),
            MotAffirmation(
                "Exam Prep", "Sprint Mode",
                "Lock in now, celebrate later.",
                "Exam Prep", MotYellow
            )
        )
    }
    val enabled = remember { mutableStateListOf(true, true, true, true) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MotBackground)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 110.dp)
        ) {
            MotTopBar()
            Spacer(Modifier.height(16.dp))

            MotCatalystCard()
            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text("Search quotes, mantras, or authors...", color = MotHint, fontSize = 14.sp)
                },
                leadingIcon = {
                    Icon(Icons.Filled.Search, null, tint = MotHint, modifier = Modifier.size(20.dp))
                },
                trailingIcon = {
                    Icon(Icons.Filled.Settings, null, tint = MotHint, modifier = Modifier.size(20.dp))
                },
                singleLine = true,
                shape = RoundedCornerShape(20.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = MotInk,
                    unfocusedBorderColor = Color.Transparent,
                    cursorColor = MotInk
                )
            )

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf("All", "Focus", "Daily", "Exam Prep", "Rest").forEach { label ->
                    val selected = label == selectedFilter
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(if (selected) MotInk else Color.White)
                            .clickable { selectedFilter = label }
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = label,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            color = if (selected) Color.White else MotInk
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Affirmation Feed",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MotInk
                )
                Text(
                    "${enabled.count { it }} in active rotation",
                    fontSize = 11.sp,
                    color = MotHint
                )
            }

            Spacer(Modifier.height(10.dp))

            affirmations.forEachIndexed { index, item ->
                val matchesFilter = selectedFilter == "All" ||
                        item.tag == selectedFilter ||
                        item.category == selectedFilter
                val matchesSearch = search.isBlank() ||
                        item.quote.contains(search.trim(), ignoreCase = true) ||
                        item.source.contains(search.trim(), ignoreCase = true)

                if (matchesFilter && matchesSearch) {
                    MotAffirmationCard(
                        item = item,
                        checked = enabled[index],
                        onCheckedChange = { enabled[index] = it }
                    )
                    Spacer(Modifier.height(10.dp))
                }
            }

            Spacer(Modifier.height(4.dp))
            MotSmartDelivery()
            Spacer(Modifier.height(16.dp))

            MotAddCard(
                text = newText,
                onTextChange = { newText = it },
                onSave = { newText = "" }
            )
        }

        MotBottomNav(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        )
    }
}

@Composable
private fun MotTopBar() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(40.dp)
    ) {
        Text(
            "LockIn",
            modifier = Modifier.align(Alignment.Center),
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = MotInk
        )
        Row(
            modifier = Modifier.align(Alignment.CenterEnd),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Filled.Notifications, "Notifications",
                tint = MotInk, modifier = Modifier.size(22.dp)
            )
            Spacer(Modifier.width(12.dp))
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(MotYellow),
                contentAlignment = Alignment.Center
            ) {
                Text("S", fontWeight = FontWeight.Bold, color = MotInk)
            }
        }
    }
}

@Composable
private fun MotCatalystCard() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(MotYellow)
            .padding(16.dp),
        verticalAlignment = Alignment.Top
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Star, null, tint = MotInk, modifier = Modifier.size(14.dp))
                Spacer(Modifier.width(6.dp))
                Text(
                    "DAILY CATALYST",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = MotInk
                )
            }
            Spacer(Modifier.height(8.dp))
            Text(
                "\u201CSmall steps every day add up to big results.\u201D",
                fontSize = 19.sp,
                lineHeight = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                color = MotInk
            )
            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(7.dp)
                        .clip(CircleShape)
                        .background(MotGreen)
                )
                Spacer(Modifier.width(6.dp))
                Text("Active in your lock-screen feed", fontSize = 11.sp, color = MotInk)
            }
        }
        Icon(Icons.Filled.Edit, "Edit", tint = MotInk, modifier = Modifier.size(18.dp))
    }
}

@Composable
private fun MotAffirmationCard(
    item: MotAffirmation,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color.White)
            .padding(14.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(item.tagColor)
                    .padding(horizontal = 10.dp, vertical = 3.dp)
            ) {
                Text(item.tag, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = MotInk)
            }
            Spacer(Modifier.width(8.dp))
            Text(item.source, fontSize = 11.sp, color = MotHint)
        }

        Spacer(Modifier.height(12.dp))

        Text(
            "\u201C${item.quote}\u201D",
            fontSize = 17.sp,
            lineHeight = 22.sp,
            fontWeight = FontWeight.ExtraBold,
            color = MotInk
        )

        Spacer(Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                Icon(Icons.Filled.Edit, "Edit", tint = MotHint, modifier = Modifier.size(18.dp))
                Icon(Icons.Filled.Share, "Share", tint = MotHint, modifier = Modifier.size(18.dp))
            }
            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = MotInk,
                    checkedBorderColor = Color.Transparent,
                    uncheckedThumbColor = Color.White,
                    uncheckedTrackColor = Color(0xFFD5D5DD),
                    uncheckedBorderColor = Color.Transparent
                )
            )
        }
    }
}

@Composable
private fun MotSmartDelivery() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFFEAEAF2))
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) {
            Text("\u23F1", fontSize = 20.sp)
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text("Smart Delivery", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = MotInk)
            Text("Delivered on your study timer breaks.", fontSize = 11.sp, color = MotHint)
        }
        Icon(Icons.Filled.Check, null, tint = MotGreen, modifier = Modifier.size(20.dp))
    }
}

@Composable
private fun MotAddCard(
    text: String,
    onTextChange: (String) -> Unit,
    onSave: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Color.White)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Add, null, tint = MotInk, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text(
                    "Add Daily Affirmation",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = MotInk
                )
            }
            Text("Custom Mantra", fontSize = 11.sp, color = MotHint)
        }

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = text,
            onValueChange = onTextChange,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 90.dp),
            placeholder = {
                Text("Type a phrase that fuels your focus...", color = MotHint, fontSize = 13.sp)
            },
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color(0xFFF1F1F6),
                unfocusedContainerColor = Color(0xFFF1F1F6),
                focusedBorderColor = MotInk,
                unfocusedBorderColor = Color.Transparent,
                cursorColor = MotInk
            )
        )

        Spacer(Modifier.height(12.dp))

        Text(
            "QUICK PRESET TAG",
            fontSize = 10.sp,
            fontWeight = FontWeight.SemiBold,
            color = MotHint
        )
        Spacer(Modifier.height(6.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf(
                "Focus" to MotGrayChip,
                "Mindset" to MotYellow,
                "Wellness" to MotPink,
                "Exam Prep" to MotYellow
            ).forEach { (label, color) ->
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(color)
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(label, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = MotInk)
                }
            }
        }

        Spacer(Modifier.height(14.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Refresh, null, tint = MotInk, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text("Inspire me", fontSize = 12.sp, fontWeight = FontWeight.Medium, color = MotInk)
            }
            Button(
                onClick = onSave,
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MotInk,
                    contentColor = Color.White
                )
            ) {
                Icon(Icons.Filled.Check, null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text("Save to Deck", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun MotBottomNav(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(50))
            .background(MotInk)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        MotNavItem("\uD83D\uDCCA", "Activity", false)
        MotNavItem("\u26A1", "Motivation", true)
        MotNavItem("\uD83D\uDCD6", "Subjects", false)
        MotNavItem("\uD83D\uDC65", "", false)
    }
}

@Composable
private fun MotNavItem(icon: String, label: String, selected: Boolean) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(if (selected) MotYellow else Color.Transparent)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(icon, fontSize = 14.sp)
        if (label.isNotEmpty()) {
            Spacer(Modifier.width(6.dp))
            Text(
                label,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = if (selected) MotInk else Color.White
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun MotivationAndFocusPreview() {
    LockinsafaltaTheme {
        MotivationAndFocusScreen()
    }
}