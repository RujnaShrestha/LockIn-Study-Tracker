package com.example.lockin.view

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import com.example.lockin.viewmodel.GoalViewModel
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import com.example.lockin.R
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.ui.graphics.StrokeCap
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

class DailyGoals : ComponentActivity() {

    private val viewModel: GoalViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockInTheme {
                val context = LocalContext.current

                LaunchedEffect(viewModel.message) {
                    viewModel.message?.let {
                        Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
                        viewModel.clearMessage()
                    }
                }

                DailyGoalsBody(
                    goalMinutes = viewModel.goal.dailyMinutes,
                    todayMinutes = viewModel.todayMinutes,
                    onBack = { finish() },
                    onSave = { viewModel.saveGoal(it) }
                )
            }
        }
    }
}

@Composable
fun DailyGoalsBody(
    goalMinutes: Int,
    todayMinutes: Int,
    onBack: () -> Unit = {},
    onSave: (Int) -> Unit = {}
) {
    var pickedMinutes by remember(goalMinutes) { mutableIntStateOf(goalMinutes) }
    var showCustom by remember { mutableStateOf(false) }
    val presets = listOf("2 hrs" to 120, "4 hrs" to 240, "6 hrs" to 360)
    val reached = todayMinutes >= goalMinutes
    val progress = (todayMinutes.toFloat() / goalMinutes.coerceAtLeast(1)).coerceIn(0f, 1f)
    var selectedNav by remember { mutableStateOf("Home") }

    CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides Dp.Unspecified) {
        Column(modifier = Modifier.fillMaxSize().background(color = CreamLight)) {
            Spacer(modifier = Modifier.height(48.dp))
            Column(modifier = Modifier.weight(1f).verticalScroll(rememberScrollState())) {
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
                        "Daily Goal",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = Chocopie,
                        modifier = Modifier.weight(1f).padding(start = 14.dp)
                    )
                }

                Text(
                    "Pick a daily study target to stay motivated.",
                    fontSize = 15.sp,
                    color = Chocopie,
                    modifier = Modifier.padding(start = 20.dp, bottom = 12.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    (presets + ("Custom" to 0)).forEach { (label, minutes) ->
                        val selected = if (minutes == 0) presets.none { it.second == pickedMinutes }
                        else minutes == pickedMinutes
                        TextButton(
                            onClick = { if (minutes == 0) showCustom = true else pickedMinutes = minutes },
                            modifier = Modifier.weight(1f).height(46.dp)
                                .border(1.dp, if (selected) Chocopie else CardBorder, RoundedCornerShape(20.dp)),
                            shape = RoundedCornerShape(20.dp),
                            contentPadding = PaddingValues(0.dp),
                            colors = ButtonDefaults.textButtonColors(
                                containerColor = if (selected) Chocopie else Color.White,
                                contentColor = if (selected) Color.White else Chocopie
                            )
                        ) {
                            Text(label, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }

                Card(
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, CardBorder),
                    modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 16.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Box(modifier = Modifier.size(168.dp).clip(CircleShape).background(Blue))
                            CircularProgressIndicator(
                                progress = { progress },
                                modifier = Modifier.size(190.dp),
                                color = Chocopie,
                                trackColor = Blue,
                                strokeWidth = 22.dp,
                                strokeCap = StrokeCap.Butt
                            )
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(goalText(todayMinutes), fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Chocopie)
                                Text("of ${goalText(goalMinutes)}", fontSize = 12.sp, color = Chocopie)
                            }
                        }
                        Text(
                            if (reached) "You reached today's goal"
                            else "${goalText(goalMinutes - todayMinutes)} left to reach today's goal",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = Chocopie,
                            modifier = Modifier.padding(top = 20.dp)
                        )
                    }
                }

                if (reached) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 14.dp)
                            .clip(shape = RoundedCornerShape(20.dp)).background(color = Butter).padding(all = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier.size(40.dp).clip(CircleShape).background(Color.White),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                painterResource(id = R.drawable.baseline_emoji_events_24),
                                contentDescription = "Trophy",
                                tint = Chocopie,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Column(modifier = Modifier.padding(start = 12.dp)) {
                            Text("Goal reached!", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Chocopie)
                            Text("You hit ${goalText(goalMinutes)} today.", fontSize = 12.sp, color = Chocopie)
                        }
                    }
                }

                ElevatedButton(
                    onClick = { onSave(pickedMinutes) },
                    modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 14.dp).height(54.dp),
                    shape = RoundedCornerShape(27.dp),
                    colors = ButtonDefaults.elevatedButtonColors(containerColor = Chocopie, contentColor = Color.White)
                ) {
                    Icon(
                        painterResource(id = R.drawable.baseline_track_changes_24),
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Text("Save goal", fontSize = 16.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(start = 8.dp))
                }

                Spacer(modifier = Modifier.height(16.dp))
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.align(Alignment.CenterHorizontally)
                    .padding(bottom = 16.dp)
                    .clip(shape = RoundedCornerShape(30.dp)).background(color = Color.White)
                    .border(1.dp, CardBorder, RoundedCornerShape(30.dp))
                    .padding(all = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                GoalNavButton(R.drawable.baseline_home_24, "Home", selectedNav == "Home") { selectedNav = "Home" }
                GoalNavButton(R.drawable.baseline_access_time_24, "Timer", selectedNav == "Timer") { selectedNav = "Timer" }
                GoalNavButton(R.drawable.outline_check_box_24, "Tasks", selectedNav == "Tasks") { selectedNav = "Tasks" }
                GoalNavButton(R.drawable.baseline_bar_chart_24, "Stats", selectedNav == "Stats") { selectedNav = "Stats" }
                GoalNavButton(R.drawable.baseline_grid_view_24, "More", selectedNav == "More") { selectedNav = "More" }
            }
        }
    }

    if (showCustom) {
        var hours by remember { mutableStateOf((pickedMinutes / 60).toString()) }
        var mins by remember { mutableStateOf((pickedMinutes % 60).toString()) }
        val total = (hours.toIntOrNull() ?: 0) * 60 + (mins.toIntOrNull() ?: 0)
        val numberKeys = KeyboardOptions(keyboardType = KeyboardType.Number)

        AlertDialog(
            onDismissRequest = { showCustom = false },
            title = { Text("Custom goal") },
            text = {
                Column {
                    OutlinedTextField(
                        value = hours,
                        onValueChange = { if (it.length <= 2) hours = it.filter(Char::isDigit) },
                        label = { Text("Hours") },
                        keyboardOptions = numberKeys,
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = mins,
                        onValueChange = { if (it.length <= 2) mins = it.filter(Char::isDigit) },
                        label = { Text("Minutes") },
                        keyboardOptions = numberKeys,
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        pickedMinutes = total
                        showCustom = false
                    },
                    enabled = total in 1..1440
                ) { Text("OK") }
            },
            dismissButton = { TextButton(onClick = { showCustom = false }) { Text("Cancel") } }
        )
    }
}

private fun goalText(minutes: Int): String {
    val h = minutes / 60
    val m = minutes % 60
    return when {
        h == 0 -> "${m}m"
        m == 0 -> "${h}h"
        else -> "${h}h ${m}m"
    }
}

@Composable
fun GoalNavButton(icon: Int, label: String, selected: Boolean, onClick: () -> Unit) {
    IconButton(
        onClick = onClick,
        modifier = Modifier.size(44.dp),
        colors = IconButtonDefaults.iconButtonColors(
            containerColor = if (selected) Blue else Color.Transparent,
            contentColor = Chocopie
        )
    ) {
        Icon(painterResource(id = icon), contentDescription = label, modifier = Modifier.size(22.dp))
    }
}

@Preview
@Composable
fun DailyGoalsPreview() {
    LockInTheme {
        DailyGoalsBody(goalMinutes = 240, todayMinutes = 160)
    }
}