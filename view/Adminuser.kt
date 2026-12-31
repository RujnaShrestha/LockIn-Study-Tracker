package com.example.lockin_safalta.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.People
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lockin_safalta.model.UserModel
import com.example.lockin_safalta.repo.UserRepoImpl
import com.example.lockin_safalta.ui.theme.*
import kotlinx.coroutines.launch

private val Bg = LockBg
private val Brown = LockInk
private val Bar = LockBrown
private val BrownSoft = LockMuted
private val Yellow = LockYellow
private val BlueTint = LockBlue
private val BeigeTint = LockBeige
private val BlockedBg = LockPink
private val BlockedText = LockRed
private val Border = LockBorder

private const val PAGE_SIZE = 5

class AdminUserActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            LockinsafaltaTheme {
                AdminUsersScreen(
                    onHome = {
                        finish()
                    }
                )
            }
        }
    }
}

@Composable
fun AdminUsersScreen(
    previewUsers: List<UserModel>? = null,
    onHome: () -> Unit = {}
) {
    val isPreview = LocalInspectionMode.current || previewUsers != null

    val userRepo = remember(isPreview) {
        if (isPreview) null else UserRepoImpl()
    }

    val users = remember {
        mutableStateListOf<UserModel>().apply {
            if (previewUsers != null) {
                addAll(previewUsers)
            }
        }
    }

    var query by remember { mutableStateOf("") }
    var filter by remember { mutableStateOf("All") }
    var page by remember { mutableIntStateOf(0) }
    var isLoading by remember { mutableStateOf(!isPreview) }
    var loadError by remember { mutableStateOf(false) }
    var userToDelete by remember { mutableStateOf<UserModel?>(null) }
    var busyUid by remember { mutableStateOf<String?>(null) }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(isPreview) {
        if (isPreview) {
            users.clear()
            users.addAll(previewUsers ?: emptyList())
            isLoading = false
        } else {
            isLoading = true
            loadError = false

            userRepo?.getAllUsers { result ->
                users.clear()
                users.addAll(result)
                isLoading = false
            }
        }
    }

    val activeCount = users.count { !it.blocked }
    val blockedCount = users.count { it.blocked }

    val filtered = users.filter { user ->
        val matchesFilter = when (filter) {
            "Active" -> !user.blocked
            "Blocked" -> user.blocked
            else -> true
        }

        val matchesQuery = query.isBlank() ||
                user.name.contains(query, ignoreCase = true) ||
                user.email.contains(query, ignoreCase = true)

        matchesFilter && matchesQuery
    }

    val totalPages = maxOf(
        1,
        (filtered.size + PAGE_SIZE - 1) / PAGE_SIZE
    )

    val currentPage = page.coerceIn(0, totalPages - 1)

    val pageItems = filtered
        .drop(currentPage * PAGE_SIZE)
        .take(PAGE_SIZE)

    if (userToDelete != null) {
        val target = userToDelete!!

        AlertDialog(
            onDismissRequest = {
                userToDelete = null
            },
            title = {
                Text("Delete user?")
            },
            text = {
                Text(
                    "Remove ${target.name}'s record from the database? " +
                            "This does not delete their Firebase Authentication account."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        userToDelete = null
                        busyUid = target.uid

                        if (isPreview || userRepo == null) {
                            users.removeAll {
                                it.uid == target.uid
                            }
                            busyUid = null
                        } else {
                            userRepo.deleteUser(target.uid) { success, message ->
                                busyUid = null

                                if (success) {
                                    users.removeAll {
                                        it.uid == target.uid
                                    }
                                }

                                scope.launch {
                                    snackbarHostState.showSnackbar(message)
                                }
                            }
                        }
                    }
                ) {
                    Text(
                        "Delete",
                        color = BlockedText
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        userToDelete = null
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }

    Scaffold(
        containerColor = Bg,
        contentColor = Brown,
        snackbarHost = {
            SnackbarHost(snackbarHostState) { data ->
                Snackbar(
                    data,
                    containerColor = Bar,
                    contentColor = Color.White
                )
            }
        },
        bottomBar = {
            AdminBottomBar(selected = 1) { index ->
                when (index) {
                    0 -> onHome()

                    1 -> Unit

                    2, 3 -> {
                        scope.launch {
                            snackbarHostState.currentSnackbarData?.dismiss()

                            snackbarHostState.showSnackbar(
                                if (index == 2) {
                                    "Content screen coming soon"
                                } else {
                                    "Alerts screen coming soon"
                                }
                            )
                        }
                    }
                }
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .statusBarsPadding()
                .fillMaxSize()
                .padding(horizontal = 20.dp)
        ) {

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Column {
                    Text(
                        "ADMIN",
                        fontSize = 11.sp,
                        color = BrownSoft,
                        fontWeight = FontWeight.SemiBold
                    )

                    Text(
                        "Users",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Brown
                    )
                }

                Surface(
                    shape = RoundedCornerShape(50),
                    color = Yellow,
                    modifier = Modifier.padding(top = 8.dp)
                ) {
                    Text(
                        "$activeCount active users",
                        modifier = Modifier.padding(
                            horizontal = 12.dp,
                            vertical = 6.dp
                        ),
                        fontSize = 11.sp,
                        color = Brown,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = query,
                onValueChange = {
                    query = it
                    page = 0
                },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text(
                        "Search by name or email",
                        color = BrownSoft
                    )
                },
                leadingIcon = {
                    Icon(
                        Icons.Default.Search,
                        contentDescription = "Search",
                        tint = Brown
                    )
                },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(
                            onClick = {
                                query = ""
                                page = 0
                            }
                        ) {
                            Icon(
                                Icons.Default.Close,
                                contentDescription = "Clear",
                                tint = Brown
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(50),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    unfocusedBorderColor = Border,
                    focusedBorderColor = Bar,
                    focusedTextColor = Brown,
                    unfocusedTextColor = Brown,
                    cursorColor = Brown
                )
            )

            Spacer(Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterPill(
                    "All ${users.size}",
                    filter == "All"
                ) {
                    filter = "All"
                    page = 0
                }

                FilterPill(
                    "Active $activeCount",
                    filter == "Active"
                ) {
                    filter = "Active"
                    page = 0
                }

                FilterPill(
                    "Blocked $blockedCount",
                    filter == "Blocked"
                ) {
                    filter = "Blocked"
                    page = 0
                }
            }

            Spacer(Modifier.height(12.dp))

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                shape = RoundedCornerShape(24.dp),
                color = Color.White,
                border = BorderStroke(1.dp, Border)
            ) {
                when {
                    isLoading -> {
                        Box(
                            Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(color = Bar)
                        }
                    }

                    loadError -> {
                        Box(
                            Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "Unable to load users",
                                color = BrownSoft
                            )
                        }
                    }

                    pageItems.isEmpty() -> {
                        Box(
                            Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "No users found",
                                color = BrownSoft
                            )
                        }
                    }

                    else -> {
                        LazyColumn {
                            items(
                                pageItems,
                                key = { it.uid }
                            ) { user ->

                                val index = users.indexOfFirst {
                                    it.uid == user.uid
                                }

                                val avatarColor = listOf(
                                    Yellow,
                                    BlueTint,
                                    BeigeTint
                                )[index.coerceAtLeast(0) % 3]

                                UserRow(
                                    user = user,
                                    avatarColor = avatarColor,
                                    enabled = busyUid == null,
                                    onToggleBlock = {
                                        val newStatus = !user.blocked
                                        busyUid = user.uid

                                        if (isPreview || userRepo == null) {
                                            val i = users.indexOfFirst {
                                                it.uid == user.uid
                                            }

                                            if (i >= 0) {
                                                users[i] = users[i].copy(
                                                    blocked = newStatus
                                                )
                                            }

                                            busyUid = null
                                        } else {
                                            userRepo.updateUserBlockStatus(
                                                user.uid,
                                                newStatus
                                            ) { success, message ->

                                                busyUid = null

                                                if (success) {
                                                    val i = users.indexOfFirst {
                                                        it.uid == user.uid
                                                    }

                                                    if (i >= 0) {
                                                        users[i] = users[i].copy(
                                                            blocked = newStatus
                                                        )
                                                    }
                                                }

                                                scope.launch {
                                                    snackbarHostState.showSnackbar(message)
                                                }
                                            }
                                        }
                                    },
                                    onDelete = {
                                        userToDelete = user
                                    }
                                )

                                HorizontalDivider(color = Border)
                            }
                        }
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    "Page ${currentPage + 1} of $totalPages",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable(
                        enabled = currentPage > 0
                    ) {
                        page = currentPage - 1
                    },
                    color = if (currentPage > 0) {
                        Brown
                    } else {
                        BrownSoft
                    }
                )

                TextButton(
                    onClick = {
                        if (currentPage < totalPages - 1) {
                            page = currentPage + 1
                        }
                    },
                    enabled = currentPage < totalPages - 1,
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = Brown,
                        disabledContentColor = BrownSoft
                    )
                ) {
                    Text(
                        "Next",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Icon(
                        Icons.Default.ChevronRight,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun FilterPill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(50),
        color = if (selected) Bar else Color.White,
        border = if (selected) null else BorderStroke(1.dp, Border),
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .clickable {
                onClick()
            }
    ) {
        Text(
            label,
            modifier = Modifier.padding(
                horizontal = 16.dp,
                vertical = 8.dp
            ),
            color = if (selected) Color.White else Brown,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun UserRow(
    user: UserModel,
    avatarColor: Color,
    enabled: Boolean,
    onToggleBlock: () -> Unit,
    onDelete: () -> Unit
) {
    var menuOpen by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                start = 14.dp,
                end = 4.dp,
                top = 12.dp,
                bottom = 12.dp
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(avatarColor),
            contentAlignment = Alignment.Center
        ) {
            Text(
                user.name
                    .split(" ")
                    .mapNotNull { it.firstOrNull() }
                    .take(2)
                    .joinToString("")
                    .uppercase(),
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = Brown
            )
        }

        Spacer(Modifier.width(12.dp))

        Column(Modifier.weight(1f)) {
            Text(
                user.name,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = Brown
            )

            Text(
                "${user.email} · ${user.hours}h",
                fontSize = 11.sp,
                color = BrownSoft
            )
        }

        val bg = if (user.blocked) BlockedBg else Yellow
        val fg = if (user.blocked) BlockedText else Brown

        Surface(
            shape = RoundedCornerShape(50),
            color = bg
        ) {
            Text(
                if (user.blocked) "Blocked" else "Active",
                modifier = Modifier.padding(
                    horizontal = 10.dp,
                    vertical = 4.dp
                ),
                fontSize = 10.sp,
                color = fg,
                fontWeight = FontWeight.Bold
            )
        }

        Box {
            IconButton(
                onClick = {
                    menuOpen = true
                },
                enabled = enabled
            ) {
                Icon(
                    Icons.Default.MoreVert,
                    contentDescription = "More options",
                    tint = BrownSoft
                )
            }

            DropdownMenu(
                expanded = menuOpen,
                onDismissRequest = {
                    menuOpen = false
                }
            ) {

                DropdownMenuItem(
                    text = {
                        Text(
                            if (user.blocked) "Unblock" else "Block",
                            color = Brown
                        )
                    },
                    onClick = {
                        menuOpen = false
                        onToggleBlock()
                    }
                )

                DropdownMenuItem(
                    text = {
                        Text(
                            "Delete",
                            color = BlockedText
                        )
                    },
                    onClick = {
                        menuOpen = false
                        onDelete()
                    }
                )
            }
        }
    }
}

@Composable
private fun AdminBottomBar(
    selected: Int,
    onSelect: (Int) -> Unit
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

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(
                horizontal = 16.dp,
                vertical = 12.dp
            )
    ) {
        Surface(
            shape = RoundedCornerShape(32.dp),
            color = Bar,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                items.forEachIndexed { index, item ->

                    val isSelected = selected == index
                    val tint = if (isSelected) Brown else Color.White

                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(
                                if (isSelected) Yellow
                                else Color.Transparent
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
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AdminUsersPreview() {
    val sampleUsers = listOf(
        UserModel(
            uid = "preview1",
            name = "Aarav S.",
            email = "aarav@mail.com",
            hours = 42
        ),
        UserModel(
            uid = "preview2",
            name = "Sita K.",
            email = "sita@mail.com",
            hours = 35
        ),
        UserModel(
            uid = "preview3",
            name = "Ravi T.",
            email = "ravi@mail.com",
            hours = 28,
            blocked = true
        ),
        UserModel(
            uid = "preview4",
            name = "Mina P.",
            email = "mina@mail.com",
            hours = 21
        ),
        UserModel(
            uid = "preview5",
            name = "Bikash G.",
            email = "bikash@mail.com",
            hours = 14
        )
    )

    LockinsafaltaTheme {
        AdminUsersScreen(
            previewUsers = sampleUsers
        )
    }
}