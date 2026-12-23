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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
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
import com.example.lockin.R

class AdminContent : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LockInTheme {
                AdminContentBody()
            }
        }
    }
}

@Composable
fun AdminContentBody(
    onAdd: () -> Unit = {},
    onEdit: (String) -> Unit = {},
    onDelete: (String) -> Unit = {},
    onQuickUpload: () -> Unit = {}
) {
    var selectedTab by remember { mutableStateOf("Subjects") }
    var selectedNav by remember { mutableStateOf("Content") }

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
                    Column(modifier = Modifier.weight(1f)) {
                        Text("ADMIN", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = Chocopie)
                        Text("Content", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Chocopie)
                    }
                    TextButton(
                        onClick = onAdd,
                        modifier = Modifier.height(36.dp),
                        shape = RoundedCornerShape(18.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        colors = ButtonDefaults.textButtonColors(containerColor = Chocopie, contentColor = Color.White)
                    ) {
                        Text("+ Add", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
                        .clip(RoundedCornerShape(24.dp)).background(Color.White)
                        .border(1.dp, CardBorder, RoundedCornerShape(24.dp))
                        .padding(4.dp)
                ) {
                    listOf("Subjects", "Music", "Resources").forEach { tab ->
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

                ContentRow(R.drawable.outline_calculate_24, Butter, "Mathematics", "14 learners · STEM", onEdit, onDelete)
                ContentRow(R.drawable.outline_biotech_24, Blue, "Biology", "11 learners · Science", onEdit, onDelete)
                ContentRow(R.drawable.outline_terminal_24, Butter, "Computer Science", "19 learners · Tech", onEdit, onDelete)
                ContentRow(R.drawable.outline_history_edu_24, Blue, "History", "8 learners · Humanities", onEdit, onDelete)

                TextButton(
                    onClick = onQuickUpload,
                    modifier = Modifier.fillMaxWidth().padding(top = 16.dp).height(64.dp)
                        .drawBehind {
                            drawRoundRect(
                                color = Chocopie,
                                cornerRadius = CornerRadius(16.dp.toPx()),
                                style = Stroke(
                                    width = 1.5.dp.toPx(),
                                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 10f))
                                )
                            )
                        },
                    shape = RoundedCornerShape(16.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp),
                    colors = ButtonDefaults.textButtonColors(contentColor = Chocopie)
                ) {
                    Icon(
                        painterResource(id = R.drawable.outline_cloud_upload_24),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                    Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                        Text("Quick Upload", fontSize = 15.sp, fontWeight = FontWeight.Bold)
                        Text("Drop audio or study PDFs", fontSize = 11.sp)
                    }
                    Icon(
                        painterResource(id = R.drawable.baseline_arrow_forward_24),
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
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
fun ContentRow(
    icon: Int,
    iconBg: Color,
    title: String,
    meta: String,
    onEdit: (String) -> Unit,
    onDelete: (String) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
            .clip(RoundedCornerShape(16.dp)).background(Color.White)
            .border(1.dp, CardBorder, RoundedCornerShape(16.dp))
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(42.dp).clip(RoundedCornerShape(8.dp)).background(iconBg),
            contentAlignment = Alignment.Center
        ) {
            Icon(painterResource(id = icon), contentDescription = null, tint = Chocopie, modifier = Modifier.size(22.dp))
        }
        Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
            Text(title, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Chocopie)
            Text(meta, fontSize = 11.sp, color = Chocopie)
        }
        IconButton(onClick = { onEdit(title) }, modifier = Modifier.size(32.dp)) {
            Icon(
                painterResource(id = R.drawable.outline_edit_24),
                contentDescription = "Edit",
                tint = Chocopie,
                modifier = Modifier.size(20.dp)
            )
        }
        IconButton(onClick = { onDelete(title) }, modifier = Modifier.size(32.dp)) {
            Icon(
                painterResource(id = R.drawable.baseline_delete_outline_24),
                contentDescription = "Delete",
                tint = Chocopie,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Preview
@Composable
fun AdminContentPreview() {
    AdminContentBody()
}