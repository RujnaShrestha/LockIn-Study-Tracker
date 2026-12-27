package com.example.lockin_safalta.view

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.ExperimentalFoundationApi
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
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.People
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lockin_safalta.model.MotivationModel
import com.example.lockin_safalta.viewmodel.MotivationViewModel
import com.example.lockin_safalta.ui.theme.LockBeige
import com.example.lockin_safalta.ui.theme.LockBg
import com.example.lockin_safalta.ui.theme.LockBlue
import com.example.lockin_safalta.ui.theme.LockBorder
import com.example.lockin_safalta.ui.theme.LockBrown
import com.example.lockin_safalta.ui.theme.LockInk
import com.example.lockin_safalta.ui.theme.LockMuted
import com.example.lockin_safalta.ui.theme.LockYellow
import com.example.lockin_safalta.ui.theme.LockinsafaltaTheme

private val SwitchOffTrack = Color(0xFFE8E1E0)

private val TagOptions = listOf(
    "Mindset",
    "Streak",
    "Exam Prep"
)

private fun tagColor(tag: String): Color = when (tag) {
    "Mindset" -> LockBlue
    "Streak" -> LockYellow
    else -> LockBeige
}

private const val DEFAULT_FEATURED_QUOTE =
    "Small steps every day add up to big results."

class MotivationAndFocusPage : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            LockinsafaltaTheme {
                MotivationAndFocusScreen(
                    onBack = {
                        finish()
                    },
                    onNavigate = { index ->
                        when (index) {
                            0 -> startActivity(
                                Intent(
                                    this,
                                    AdminDashboardActivity::class.java
                                ).addFlags(
                                    Intent.FLAG_ACTIVITY_CLEAR_TOP or
                                            Intent.FLAG_ACTIVITY_SINGLE_TOP
                                )
                            )

                            1 -> startActivity(
                                Intent(
                                    this,
                                    AdminUserActivity::class.java
                                )
                            )

                            else -> Toast.makeText(
                                this,
                                listOf(
                                    "Home",
                                    "Users",
                                    "Content",
                                    "Alerts"
                                )[index] + " screen coming soon",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun MotivationAndFocusScreen(
    modifier: Modifier = Modifier,
    onBack: () -> Unit = {},
    onNavigate: (Int) -> Unit = {},
    motivationViewModel: MotivationViewModel = viewModel()
) {
    val context = LocalContext.current

    val motivations by motivationViewModel.motivations
    val isLoading by motivationViewModel.isLoading
    val feedbackMessage by motivationViewModel.message

    val featured = motivations
        .filter { it.category == "Focus" }
        .maxByOrNull { it.createdAt }

    val featuredQuote = featured?.message ?: DEFAULT_FEATURED_QUOTE

    val messages = motivations.filter {
        it.category != "Focus"
    }

    var showNewDialog by remember {
        mutableStateOf(false)
    }

    var showEditFeatured by remember {
        mutableStateOf(false)
    }

    var messageToDelete by remember {
        mutableStateOf<MotivationModel?>(null)
    }

    LaunchedEffect(feedbackMessage) {
        if (feedbackMessage.isNotBlank()) {
            Toast.makeText(
                context,
                feedbackMessage,
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    MotivationAndFocusContent(
        modifier = modifier,
        featuredQuote = featuredQuote,
        messages = messages,
        isLoading = isLoading,
        onBack = onBack,
        onNavigate = onNavigate,
        onNewClick = {
            showNewDialog = true
        },
        onEditFeaturedClick = {
            showEditFeatured = true
        },
        onToggle = { item, enabled ->
            motivationViewModel.updateMotivation(
                item.copy(isActive = enabled)
            )
        },
        onDeleteRequest = { item ->
            messageToDelete = item
        }
    )

    if (showNewDialog) {
        MessageDialog(
            title = "New message",
            initialText = "",
            initialTag = TagOptions.first(),
            onDismiss = {
                showNewDialog = false
            },
            onConfirm = { text, tag ->
                motivationViewModel.addMotivation(
                    MotivationModel(
                        message = text,
                        category = tag ?: TagOptions.first(),
                        isActive = true,
                        createdAt = System.currentTimeMillis()
                    )
                )

                showNewDialog = false
            }
        )
    }

    if (showEditFeatured) {
        MessageDialog(
            title = "Edit quote",
            initialText = featuredQuote,
            initialTag = null,
            onDismiss = {
                showEditFeatured = false
            },
            onConfirm = { text, _ ->

                if (featured != null) {
                    motivationViewModel.updateMotivation(
                        featured.copy(message = text)
                    )
                } else {
                    motivationViewModel.addMotivation(
                        MotivationModel(
                            message = text,
                            category = "Focus",
                            isActive = true,
                            createdAt = System.currentTimeMillis()
                        )
                    )
                }

                showEditFeatured = false
            }
        )
    }

    messageToDelete?.let { item ->
        AlertDialog(
            onDismissRequest = {
                messageToDelete = null
            },
            containerColor = Color.White,
            title = {
                Text(
                    "Delete message?",
                    fontWeight = FontWeight.Bold,
                    color = LockInk
                )
            },
            text = {
                Text(
                    "This motivational message will be removed.",
                    color = LockInk
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        motivationViewModel.deleteMotivation(item.id)
                        messageToDelete = null
                    }
                ) {
                    Text("Delete", color = LockBrown)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        messageToDelete = null
                    }
                ) {
                    Text("Cancel", color = LockMuted)
                }
            }
        )
    }
}

@Composable
private fun MotivationAndFocusContent(
    modifier: Modifier = Modifier,
    featuredQuote: String,
    messages: List<MotivationModel>,
    isLoading: Boolean,
    onBack: () -> Unit,
    onNavigate: (Int) -> Unit,
    onNewClick: () -> Unit,
    onEditFeaturedClick: () -> Unit,
    onToggle: (MotivationModel, Boolean) -> Unit,
    onDeleteRequest: (MotivationModel) -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(LockBg)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(
                    start = 20.dp,
                    end = 20.dp,
                    top = 12.dp,
                    bottom = 110.dp
                )
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                        .border(
                            1.dp,
                            LockBorder,
                            CircleShape
                        )
                        .clickable {
                            onBack()
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Filled.ChevronLeft,
                        contentDescription = "Back",
                        tint = LockInk,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Spacer(Modifier.width(12.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        "ADMIN",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = LockMuted
                    )

                    Text(
                        "Motivation",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = LockInk
                    )
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(LockBrown)
                        .clickable {
                            onNewClick()
                        }
                        .padding(
                            horizontal = 16.dp,
                            vertical = 10.dp
                        )
                ) {
                    Text(
                        "+ New",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            Spacer(Modifier.height(18.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(28.dp))
                    .background(LockYellow)
                    .padding(18.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(Color.White)
                            .padding(
                                horizontal = 12.dp,
                                vertical = 5.dp
                            )
                    ) {
                        Text(
                            "Active Today",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = LockInk
                        )
                    }

                    Text(
                        "99",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = LockInk
                    )
                }

                Spacer(Modifier.height(14.dp))

                Text(
                    "\u201C$featuredQuote\u201D",
                    fontSize = 20.sp,
                    lineHeight = 26.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = LockInk
                )

                Spacer(Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "\u2014 Focus",
                        fontSize = 11.sp,
                        color = LockInk
                    )

                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Color.White)
                            .clickable {
                                onEditFeaturedClick()
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Filled.Edit,
                            contentDescription = "Edit",
                            tint = LockInk,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Scheduled Messages",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = LockInk
                )

                Text(
                    "${messages.count { it.isActive }} queued",
                    fontSize = 11.sp,
                    color = LockMuted
                )
            }

            Spacer(Modifier.height(10.dp))

            if (isLoading) {
                Text(
                    "Loading messages...",
                    fontSize = 12.sp,
                    color = LockMuted
                )
            } else if (messages.isEmpty()) {
                Text(
                    "No motivational messages yet.",
                    fontSize = 12.sp,
                    color = LockMuted
                )
            } else {
                messages.forEach { item ->
                    MessageCard(
                        item = item,
                        onToggle = { enabled ->
                            onToggle(item, enabled)
                        },
                        onDeleteRequest = {
                            onDeleteRequest(item)
                        }
                    )

                    Spacer(Modifier.height(10.dp))
                }
            }
        }

        MotBottomNav(
            selected = 0,
            onSelect = onNavigate,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(
                    horizontal = 16.dp,
                    vertical = 12.dp
                )
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun MessageCard(
    item: MotivationModel,
    onToggle: (Boolean) -> Unit,
    onDeleteRequest: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .combinedClickable(
                onClick = {},
                onLongClick = onDeleteRequest
            ),
        shape = RoundedCornerShape(20.dp),
        color = Color.White,
        border = BorderStroke(
            1.dp,
            LockBorder
        )
    ) {
        Row(
            modifier = Modifier.padding(
                start = 14.dp,
                end = 8.dp,
                top = 12.dp,
                bottom = 12.dp
            ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    "\u201C${item.message}\u201D",
                    fontSize = 12.sp,
                    lineHeight = 17.sp,
                    color = LockInk
                )

                Spacer(Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(tagColor(item.category))
                        .padding(
                            horizontal = 10.dp,
                            vertical = 3.dp
                        )
                ) {
                    Text(
                        item.category,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = LockInk
                    )
                }
            }

            Spacer(Modifier.width(8.dp))

            Switch(
                checked = item.isActive,
                onCheckedChange = onToggle,
                modifier = Modifier.scale(0.85f),
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = LockBrown,
                    checkedBorderColor = Color.Transparent,
                    uncheckedThumbColor = Color.White,
                    uncheckedTrackColor = SwitchOffTrack,
                    uncheckedBorderColor = Color.Transparent
                )
            )
        }
    }
}

@Composable
private fun MessageDialog(
    title: String,
    initialText: String,
    initialTag: String?,
    onDismiss: () -> Unit,
    onConfirm: (String, String?) -> Unit
) {
    var text by remember(initialText) {
        mutableStateOf(initialText)
    }

    var tag by remember(initialTag) {
        mutableStateOf(initialTag)
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        title = {
            Text(
                title,
                fontWeight = FontWeight.ExtraBold,
                color = LockInk
            )
        },
        text = {
            Column {
                OutlinedTextField(
                    value = text,
                    onValueChange = {
                        text = it
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 90.dp),
                    placeholder = {
                        Text(
                            "Type a motivating message...",
                            color = LockMuted,
                            fontSize = 13.sp
                        )
                    },
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedBorderColor = LockBrown,
                        unfocusedBorderColor = LockBorder,
                        focusedTextColor = LockInk,
                        unfocusedTextColor = LockInk,
                        cursorColor = LockInk
                    )
                )

                if (initialTag != null) {
                    Spacer(Modifier.height(12.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        TagOptions.forEach { option ->
                            val selected = option == tag

                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .background(
                                        if (selected) {
                                            LockBrown
                                        } else {
                                            tagColor(option)
                                        }
                                    )
                                    .clickable {
                                        tag = option
                                    }
                                    .padding(
                                        horizontal = 12.dp,
                                        vertical = 6.dp
                                    )
                            ) {
                                Text(
                                    option,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (selected) {
                                        Color.White
                                    } else {
                                        LockInk
                                    }
                                )
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onConfirm(text.trim(), tag)
                },
                enabled = text.isNotBlank()
            ) {
                Text(
                    "Save",
                    fontWeight = FontWeight.Bold,
                    color = if (text.isNotBlank()) {
                        LockBrown
                    } else {
                        LockMuted
                    }
                )
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss
            ) {
                Text(
                    "Cancel",
                    color = LockMuted
                )
            }
        }
    )
}

@Composable
private fun MotBottomNav(
    selected: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    data class Item(
        val label: String,
        val icon: ImageVector
    )

    val items = listOf(
        Item("Home", Icons.Outlined.Home),
        Item("Users", Icons.Outlined.People),
        Item("Content", Icons.Outlined.Layers),
        Item("Alerts", Icons.Outlined.Notifications)
    )

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(32.dp),
        color = LockBrown
    ) {
        Row(
            modifier = Modifier.padding(6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEachIndexed { index, item ->
                val isSelected = selected == index

                val tint = if (isSelected) {
                    LockInk
                } else {
                    Color.White
                }

                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(
                            if (isSelected) {
                                LockYellow
                            } else {
                                Color.Transparent
                            }
                        )
                        .clickable {
                            onSelect(index)
                        }
                        .padding(
                            horizontal = 12.dp,
                            vertical = 10.dp
                        ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        item.icon,
                        contentDescription = item.label,
                        tint = tint,
                        modifier = Modifier.size(18.dp)
                    )

                    Spacer(Modifier.width(5.dp))

                    Text(
                        item.label,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = tint
                    )
                }
            }
        }
    }
}

@Preview(
    showBackground = true,
    widthDp = 360,
    heightDp = 800
)
@Composable
fun MotivationAndFocusPreview() {
    LockinsafaltaTheme {
        MotivationAndFocusContent(
            featuredQuote = DEFAULT_FEATURED_QUOTE,
            messages = listOf(
                MotivationModel(
                    id = "preview1",
                    message = "Discipline is choosing what you want most over what you want now.",
                    category = "Mindset",
                    isActive = true
                ),
                MotivationModel(
                    id = "preview2",
                    message = "Don't break the chain. 25 minutes today keeps your streak alive.",
                    category = "Streak",
                    isActive = true
                ),
                MotivationModel(
                    id = "preview3",
                    message = "One focused session now saves hours of cramming later.",
                    category = "Exam Prep",
                    isActive = false
                )
            ),
            isLoading = false,
            onBack = {},
            onNavigate = {},
            onNewClick = {},
            onEditFeaturedClick = {},
            onToggle = { _, _ -> },
            onDeleteRequest = {}
        )
    }
}