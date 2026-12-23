package com.example.lockin.view

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.example.lockin.R
import com.example.lockin.model.SubjectModel
import com.example.lockin.ui.theme.Blue
import com.example.lockin.ui.theme.Blush
import com.example.lockin.ui.theme.Butter
import com.example.lockin.ui.theme.CardBorder
import com.example.lockin.ui.theme.Chocopie
import com.example.lockin.ui.theme.CreamLight
import com.example.lockin.ui.theme.LockInTheme
import com.example.lockin.ui.theme.SkyLight
import com.example.lockin.ui.theme.Track
import com.example.lockin.viewmodel.SubjectViewModel
import kotlinx.coroutines.launch

class Subjects : ComponentActivity() {

    private val viewModel: SubjectViewModel by viewModels()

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

                SubjectBody(
                    subjects = viewModel.subjects,
                    onBack = { finish() },
                    onAdd = viewModel::addSubject,
                    onRename = viewModel::renameSubject,
                    onDelete = { viewModel.deleteSubject(it) },
                    onReorder = { viewModel.reorder(it) }
                )
            }
        }
    }
}

@Composable
fun SubjectBody(
    subjects: List<SubjectModel>,
    onBack: () -> Unit = {},
    onAdd: (String, Int) -> Boolean = { _, _ -> true },
    onRename: (String, String) -> Boolean = { _, _ -> true },
    onDelete: (String) -> Unit = {},
    onReorder: (List<String>) -> Unit = {}
) {
    val pickerColors = listOf(Chocopie, Butter, Blue, SkyLight, Track)
    var selectedColor by remember { mutableIntStateOf(0) }
    var newName by remember { mutableStateOf("") }

    var editing by remember { mutableStateOf<SubjectModel?>(null) }
    var deleting by remember { mutableStateOf<SubjectModel?>(null) }

    val items = remember { subjects.toMutableStateList() }
    var draggedId by remember { mutableStateOf<String?>(null) }
    var dragOffset by remember { mutableFloatStateOf(0f) }
    LaunchedEffect(subjects) {
        if (draggedId == null) {
            items.clear()
            items.addAll(subjects)
        }
    }
    val rowHeight = with(LocalDensity.current) { 72.dp.toPx() }

    val scrollState = rememberScrollState()
    val nameFocus = remember { FocusRequester() }
    val focusManager = LocalFocusManager.current
    val scope = rememberCoroutineScope()

    fun submit() {
        if (onAdd(newName, selectedColor)) {
            newName = ""
            focusManager.clearFocus()
        }
    }

    fun finishDrag() {
        draggedId = null
        dragOffset = 0f
        onReorder(items.map { it.id })
    }

    CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides Dp.Unspecified) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(CreamLight)
                .statusBarsPadding()
                .imePadding()
                .verticalScroll(scrollState)
        ) {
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
                    onClick = {
                        scope.launch {
                            scrollState.animateScrollTo(scrollState.maxValue)
                            nameFocus.requestFocus()
                        }
                    },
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

            if (items.isEmpty()) {
                Text(
                    "No subjects yet. Add your first one below.",
                    fontSize = 14.sp,
                    color = Chocopie,
                    modifier = Modifier.padding(horizontal = 25.dp, vertical = 16.dp)
                )
            }

            items.forEach { subject ->
                key(subject.id) {
                    val isDragged = subject.id == draggedId
                    SubjectRow(
                        subject = subject,
                        avatarColor = pickerColors.getOrElse(subject.colorIndex) { Chocopie },
                        initialColor = if (subject.colorIndex == 0) Color.White else Chocopie,
                        onEdit = { editing = subject },
                        onDelete = { deleting = subject },
                        onDragStart = {
                            draggedId = subject.id
                            dragOffset = 0f
                        },
                        onDrag = { dy ->
                            dragOffset += dy
                            val index = items.indexOfFirst { it.id == draggedId }
                            if (index != -1 && dragOffset > rowHeight / 2 && index < items.lastIndex) {
                                items.add(index + 1, items.removeAt(index))
                                dragOffset -= rowHeight
                            } else if (index > 0 && dragOffset < -rowHeight / 2) {
                                items.add(index - 1, items.removeAt(index))
                                dragOffset += rowHeight
                            }
                        },
                        onDragEnd = { finishDrag() },
                        modifier = Modifier
                            .zIndex(if (isDragged) 1f else 0f)
                            .graphicsLayer { translationY = if (isDragged) dragOffset else 0f }
                    )
                }
            }

            Column(
                modifier = Modifier.fillMaxWidth().padding(top = 6.dp, start = 25.dp, end = 25.dp, bottom = 24.dp)
                    .clip(RoundedCornerShape(20.dp)).background(Color.White)
                    .border(1.5.dp, Chocopie, RoundedCornerShape(20.dp)).padding(14.dp)
            ) {
                Text("New subject", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Chocopie)

                OutlinedTextField(
                    value = newName,
                    onValueChange = { newName = it },
                    placeholder = { Text("Subject name (must be unique)", fontSize = 14.sp, color = Chocopie) },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Words,
                        imeAction = ImeAction.Done
                    ),
                    keyboardActions = KeyboardActions(onDone = { submit() }),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Blush,
                        unfocusedContainerColor = Blush,
                        focusedBorderColor = Chocopie,
                        unfocusedBorderColor = CardBorder,
                        focusedTextColor = Chocopie,
                        unfocusedTextColor = Chocopie,
                        cursorColor = Chocopie
                    ),
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp).focusRequester(nameFocus)
                )

                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    pickerColors.forEachIndexed { index, color ->
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .border(2.dp, if (index == selectedColor) Chocopie else Color.Transparent, CircleShape)
                                .clickable { selectedColor = index }
                                .padding(4.dp)
                                .background(color, CircleShape)
                        )
                    }
                }

                ElevatedButton(
                    onClick = { submit() },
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

    editing?.let { subject ->
        var text by remember(subject.id) { mutableStateOf(subject.name) }
        AlertDialog(
            onDismissRequest = { editing = null },
            title = { Text("Rename subject") },
            text = { OutlinedTextField(value = text, onValueChange = { text = it }, singleLine = true) },
            confirmButton = {
                TextButton(onClick = { if (onRename(subject.id, text)) editing = null }) { Text("Save") }
            },
            dismissButton = { TextButton(onClick = { editing = null }) { Text("Cancel") } }
        )
    }

    deleting?.let { subject ->
        AlertDialog(
            onDismissRequest = { deleting = null },
            title = { Text("Delete ${subject.name}?") },
            text = { Text("This cannot be undone.") },
            confirmButton = {
                TextButton(onClick = {
                    onDelete(subject.id)
                    deleting = null
                }) { Text("Delete") }
            },
            dismissButton = { TextButton(onClick = { deleting = null }) { Text("Cancel") } }
        )
    }
}

@Composable
fun SubjectRow(
    subject: SubjectModel,
    avatarColor: Color,
    initialColor: Color,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onDragStart: () -> Unit,
    onDrag: (Float) -> Unit,
    onDragEnd: () -> Unit,
    modifier: Modifier = Modifier
) {
    val start by rememberUpdatedState(onDragStart)
    val drag by rememberUpdatedState(onDrag)
    val end by rememberUpdatedState(onDragEnd)

    Row(modifier = modifier.fillMaxWidth().padding(horizontal = 25.dp, vertical = 5.dp)) {
        Card(
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, CardBorder),
            modifier = Modifier.height(62.dp).weight(1f)
        ) {
            Row(
                modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .pointerInput(subject.id) {
                            detectDragGestures(
                                onDragStart = { start() },
                                onDragEnd = { end() },
                                onDragCancel = { end() },
                                onDrag = { change, amount ->
                                    change.consume()
                                    drag(amount.y)
                                }
                            )
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painterResource(id = R.drawable.baseline_drag_indicator_24),
                        contentDescription = "Reorder",
                        tint = Chocopie
                    )
                }
                Box(
                    modifier = Modifier.padding(start = 4.dp).size(40.dp).clip(CircleShape).background(avatarColor),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        subject.name.take(1).uppercase(),
                        fontSize = 12.sp, fontWeight = FontWeight.Bold, color = initialColor
                    )
                }
                Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                    Text(subject.name, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Chocopie, maxLines = 1)
                    Text(formatTotal(subject.totalMinutes), fontSize = 12.sp, color = Chocopie)
                }
                IconButton(onClick = onEdit, modifier = Modifier.size(32.dp)) {
                    Icon(
                        painterResource(id = R.drawable.outline_edit_24),
                        contentDescription = "Edit",
                        tint = Chocopie,
                        modifier = Modifier.size(20.dp)
                    )
                }
                IconButton(onClick = onDelete, modifier = Modifier.size(32.dp)) {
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

fun formatTotal(minutes: Int): String =
    "${minutes / 60}h ${(minutes % 60).toString().padStart(2, '0')}m total"

@Preview
@Composable
fun SubjectsPreview() {
    LockInTheme {
        SubjectBody(
            subjects = listOf(
                SubjectModel("1", "Calculus", 0, 1100, 0),
                SubjectModel("2", "Biology", 1, 725, 1),
                SubjectModel("3", "History", 2, 580, 2)
            )
        )
    }
}