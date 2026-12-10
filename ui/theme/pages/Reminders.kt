package com.example.lockinkashyabi.ui.theme.ui.pages

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.TrackChanges
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat

class Reminders : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        WindowInsetsControllerCompat(
            window,
            window.decorView
        ).hide(WindowInsetsCompat.Type.statusBars())

        setContent {
            MaterialTheme {
                RemindersScreen()
            }
        }
    }
}

val BackgroundColor = Color(0xFFEBECF6)
val YellowColor = Color(0xFFFFD966)
val PinkColor = Color(0xFFF5B6DA)
val GreenColor = Color(0xFFA8E3D8)
val PurpleColor = Color(0xFFCEC9FA)
val TextColor = Color(0xFF171717)


data class Reminder(
    val title: String,
    val time: String,
    val icon: ImageVector,
    val color: Color,
    val enabled: Boolean
)

@Composable
fun RemindersScreen() {

    var reminders by remember {
        mutableStateOf(
            listOf(
                Reminder(
                    "Study session",
                    "Every day · 6:00 PM",
                    Icons.Default.AccessTime,
                    YellowColor,
                    true
                ),
                Reminder(
                    "Unfinished tasks",
                    "Every day · 8:00 PM",
                    Icons.Default.CheckBox,
                    PinkColor,
                    true
                ),
                Reminder(
                    "Daily goal not met",
                    "Every day · 9:00 PM",
                    Icons.Default.TrackChanges,
                    GreenColor,
                    true
                ),
                Reminder(
                    "Weekend review",
                    "Sat · 10:00 AM",
                    Icons.Default.Notifications,
                    PurpleColor,
                    false
                )
            )
        )
    }

    var showDialog by remember { mutableStateOf(false) }
    var reminderName by remember { mutableStateOf("") }
    var reminderTime by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(horizontal = 20.dp)
    ) {


        Row(
            modifier = Modifier.padding(top = 40.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(46.dp)
                    .background(Color.White, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = TextColor
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = "Reminders",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = TextColor
            )
        }


        Text(
            text = "Get nudged to study, finish tasks and hit your goal.",
            fontSize = 14.sp,
            color = GrayText,
            modifier = Modifier.padding(
                top = 16.dp,
                bottom = 14.dp
            )
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            reminders.forEachIndexed { index, reminder ->

                ReminderCard(
                    reminder = reminder,
                    onToggle = { checked ->

                        reminders = reminders.toMutableList().also {
                            it[index] = it[index].copy(
                                enabled = checked
                            )
                        }
                    }
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // Add reminder button
        Button(
            onClick = {
                showDialog = true
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black
            ),
            shape = RoundedCornerShape(50.dp)
        ) {

            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = null,
                tint = Color.White
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "Add reminder",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(24.dp))


        BottomNavigationBar()

        Spacer(modifier = Modifier.height(20.dp))
    }

    if (showDialog) {

        AlertDialog(
            onDismissRequest = {
                showDialog = false
            },

            title = {
                Text("Add Reminder")
            },

            text = {
                Column {

                    OutlinedTextField(
                        value = reminderName,
                        onValueChange = {
                            reminderName = it
                        },
                        label = {
                            Text("Reminder name")
                        }
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = reminderTime,
                        onValueChange = {
                            reminderTime = it
                        },
                        label = {
                            Text("Reminder time")
                        },
                        placeholder = {
                            Text("Every day · 7:00 PM")
                        }
                    )
                }
            },

            confirmButton = {
                TextButton(
                    onClick = {

                        if (reminderName.isNotBlank()) {

                            reminders = reminders + Reminder(
                                title = reminderName,
                                time = reminderTime.ifBlank {
                                    "Every day"
                                },
                                icon = Icons.Default.Notifications,
                                color = PurpleColor,
                                enabled = true
                            )

                            reminderName = ""
                            reminderTime = ""
                            showDialog = false
                        }
                    }
                ) {
                    Text("Add")
                }
            },

            dismissButton = {
                TextButton(
                    onClick = {
                        showDialog = false
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
fun ReminderCard(
    reminder: Reminder,
    onToggle: (Boolean) -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .background(
                Color.White,
                RoundedCornerShape(26.dp)
            )
            .padding(horizontal = 16.dp),

        verticalAlignment = Alignment.CenterVertically
    ) {


        Box(
            modifier = Modifier
                .size(48.dp)
                .background(
                    reminder.color,
                    RoundedCornerShape(18.dp)
                ),
            contentAlignment = Alignment.Center
        ) {

            Icon(
                imageVector = reminder.icon,
                contentDescription = null,
                tint = Color.Black,
                modifier = Modifier.size(23.dp)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))


        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = reminder.title,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextColor
            )

            Spacer(modifier = Modifier.height(3.dp))

            Text(
                text = reminder.time,
                fontSize = 13.sp,
                color = GrayText
            )
        }


        Switch(
            checked = reminder.enabled,
            onCheckedChange = onToggle,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = Color.Black,
                uncheckedThumbColor = Color.White,
                uncheckedTrackColor = Color(0xFFECECF5),
                uncheckedBorderColor = Color(0xFFECECF5)
            )
        )
    }
}

@Composable
fun BottomNavigationBar() {

    var selectedItem by remember {
        mutableIntStateOf(4)
    }

    val icons = listOf(
        Icons.Default.Home,
        Icons.Default.AccessTime,
        Icons.Default.CheckBox,
        Icons.Default.BarChart,
        Icons.Default.Apps
    )

    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {

        Row(
            modifier = Modifier
                .width(300.dp)
                .height(68.dp)
                .background(
                    Color.White,
                    RoundedCornerShape(50.dp)
                )
                .padding(horizontal = 10.dp),

            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            icons.forEachIndexed { index, icon ->

                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            if (selectedItem == index)
                                PurpleColor
                            else
                                Color.Transparent,
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {

                    IconButton(
                        onClick = {
                            selectedItem = index
                        }
                    ) {

                        Icon(
                            imageVector = icon,
                            contentDescription = "Navigation $index",
                            tint = GrayText,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }
        }
    }
}


@Preview(showBackground = true, showSystemUi = false)
@Composable
fun RemindersScreenPreview() {
    MaterialTheme {
        RemindersScreen()
    }
}
