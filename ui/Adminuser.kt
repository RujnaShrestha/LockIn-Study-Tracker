package com.example.lockin_safalta

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

data class AdminUser(
    val id: Int,
    val name: String,
    val email: String,
    val hours: Int,
    val avatarColor: Color,
    val blocked: Boolean = false
)

private val Bg = Color(0xFFF4F5FD)
private val Yellow = Color(0xFFF7DD5C)
private val ActiveBg = Color(0xFFFBF0A8)
private val BlockedBg = Color(0xFFFFD6DD)
private val BlockedText = Color(0xFFC62840)

private fun sampleUsers(): List<AdminUser> {
    val colors = listOf(
        Color(0xFFF7DD5C), Color(0xFFFFD6DD), Color(0xFFE5E5EA),
        Color(0xFFFBF0A8), Color(0xFFD9C64A)
    )
    val names = listOf(
        "Aarav S.", "Sita K.", "Ravi T.", "Mina P.", "Bikash G.",
        "Anita R.", "Suman L.", "Pooja M.", "Dipesh N.", "Kriti B.",
        "Nabin T.", "Sabina G.", "Rojan K.", "Prakash D.", "Asmita S.",
        "Bishal P.", "Manisha R.", "Sagar B.", "Nisha T.", "Hari K.",
        "Roshani L.", "Kiran S.", "Sunita M.", "Umesh G.", "Binita P.",
        "Ganesh R.", "Laxmi T.", "Yogesh N."
    )
    val blockedIds = setOf(3, 9, 15, 21)
    return names.mapIndexed { i, n ->
        AdminUser(
            id = i + 1,
            name = n,
            email = n.substringBefore(" ").lowercase() + "@mail.com",
            hours = (42 - i * 3).coerceAtLeast(2),
            avatarColor = colors[i % colors.size],
            blocked = (i + 1) in blockedIds
        )
    }
}

class AdminUserActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                AdminUsersScreen()
            }
        }
    }
}


private const val PAGE_SIZE = 5

@Composable
fun AdminUsersScreen() {
    val users = remember { mutableStateListOf<AdminUser>().apply { addAll(sampleUsers()) } }
    var query by remember { mutableStateOf("") }
    var filter by remember { mutableStateOf("All") }
    var page by remember { mutableIntStateOf(0) }
    var selectedTab by remember { mutableIntStateOf(1) }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val activeCount = users.count { !it.blocked }
    val blockedCount = users.count { it.blocked }

    val filtered = users.filter { u ->
        val matchesFilter = when (filter) {
            "Active" -> !u.blocked
            "Blocked" -> u.blocked
            else -> true
        }
        val matchesQuery = query.isBlank() ||
                u.name.contains(query, ignoreCase = true) ||
                u.email.contains(query, ignoreCase = true)
        matchesFilter && matchesQuery
    }

    val totalPages = maxOf(1, (filtered.size + PAGE_SIZE - 1) / PAGE_SIZE)
    if (page >= totalPages) page = totalPages - 1
    val pageItems = filtered.drop(page * PAGE_SIZE).take(PAGE_SIZE)

    Scaffold(
        containerColor = Bg,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            AdminBottomBar(selectedTab) { index ->
                selectedTab = index
                if (index != 1) {
                    scope.launch {
                        snackbarHostState.currentSnackbarData?.dismiss()
                        snackbarHostState.showSnackbar(
                            listOf("Home", "Users", "Content", "Alerts")[index] + " screen coming soon"
                        )
                    }
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("ADMIN", fontSize = 11.sp, color = Color.Gray, fontWeight = FontWeight.Medium)
                    Text("Users", fontSize = 28.sp, fontWeight = FontWeight.Bold)
                }
                Surface(
                    shape = RoundedCornerShape(50),
                    color = BlockedBg,
                    modifier = Modifier.padding(top = 8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(Modifier.size(6.dp).clip(CircleShape).background(BlockedText))
                        Spacer(Modifier.width(6.dp))
                        Text("12 active today", fontSize = 12.sp, color = BlockedText, fontWeight = FontWeight.Medium)
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = query,
                onValueChange = { query = it; page = 0 },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Search by name or email", color = Color.DarkGray) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search") },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { query = ""; page = 0 }) {
                            Icon(Icons.Default.Close, contentDescription = "Clear")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(50),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    unfocusedBorderColor = Color.Black,
                    focusedBorderColor = Color.Black
                )
            )

            Spacer(Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterPill("All ${users.size}", filter == "All") { filter = "All"; page = 0 }
                FilterPill("Active $activeCount", filter == "Active") { filter = "Active"; page = 0 }
                FilterPill("Blocked $blockedCount", filter == "Blocked") { filter = "Blocked"; page = 0 }
            }

            Spacer(Modifier.height(12.dp))

            Surface(
                modifier = Modifier.fillMaxWidth().weight(1f),
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                border = BorderStroke(1.dp, Color(0xFFDDDDDD))
            ) {
                if (pageItems.isEmpty()) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("No users found", color = Color.Gray)
                    }
                } else {
                    LazyColumn {
                        items(pageItems, key = { it.id }) { user ->
                            UserRow(
                                user = user,
                                onToggleBlock = {
                                    val i = users.indexOfFirst { it.id == user.id }
                                    if (i >= 0) {
                                        users[i] = users[i].copy(blocked = !users[i].blocked)
                                        scope.launch {
                                            snackbarHostState.currentSnackbarData?.dismiss()
                                            snackbarHostState.showSnackbar(
                                                if (users[i].blocked) "${user.name} blocked"
                                                else "${user.name} unblocked"
                                            )
                                        }
                                    }
                                },
                                onDelete = {
                                    users.removeAll { it.id == user.id }
                                    scope.launch {
                                        snackbarHostState.currentSnackbarData?.dismiss()
                                        snackbarHostState.showSnackbar("${user.name} deleted")
                                    }
                                }
                            )
                            HorizontalDivider(color = Color(0xFFE5E5E5))
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Page ${page + 1} of $totalPages",
                    fontSize = 13.sp,
                    modifier = Modifier.clickable(enabled = page > 0) { page-- },
                    color = if (page > 0) Color.Black else Color.Gray
                )
                TextButton(
                    onClick = { if (page < totalPages - 1) page++ },
                    enabled = page < totalPages - 1
                ) {
                    Text("Next", fontWeight = FontWeight.Bold)
                    Icon(Icons.Default.ChevronRight, contentDescription = null, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}


@Composable
private fun FilterPill(label: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(50),
        color = if (selected) Color.Black else Color.White,
        border = if (selected) null else BorderStroke(1.dp, Color.Gray),
        modifier = Modifier.clip(RoundedCornerShape(50)).clickable { onClick() }
    ) {
        Text(
            label,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            color = if (selected) Color.White else Color.Black,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun UserRow(user: AdminUser, onToggleBlock: () -> Unit, onDelete: () -> Unit) {
    var menuOpen by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(40.dp).clip(CircleShape).background(user.avatarColor),
            contentAlignment = Alignment.Center
        ) {
            Text(
                user.name.split(" ").mapNotNull { it.firstOrNull() }.take(2).joinToString("").uppercase(),
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp
            )
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(user.name, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Text("${user.email} · ${user.hours}h", fontSize = 11.sp, color = Color.Gray)
        }

        val bg = if (user.blocked) BlockedBg else ActiveBg
        val fg = if (user.blocked) BlockedText else Color(0xFF5A4B00)
        Surface(shape = RoundedCornerShape(50), color = bg) {
            Row(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(Modifier.size(5.dp).clip(CircleShape).background(fg))
                Spacer(Modifier.width(4.dp))
                Text(if (user.blocked) "Blocked" else "Active", fontSize = 10.sp, color = fg, fontWeight = FontWeight.Medium)
            }
        }

        Box {
            IconButton(onClick = { menuOpen = true }) {
                Icon(Icons.Default.MoreVert, contentDescription = "More options")
            }
            DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
                DropdownMenuItem(
                    text = { Text(if (user.blocked) "Unblock" else "Block") },
                    onClick = { menuOpen = false; onToggleBlock() }
                )
                DropdownMenuItem(
                    text = { Text("Delete", color = BlockedText) },
                    onClick = { menuOpen = false; onDelete() }
                )
            }
        }
    }
}

@Composable
private fun AdminBottomBar(selected: Int, onSelect: (Int) -> Unit) {
    data class Item(val label: String, val icon: ImageVector)
    val items = listOf(
        Item("Home", Icons.Outlined.Home),
        Item("Users", Icons.Filled.People),
        Item("Content", Icons.Outlined.Layers),
        Item("Alerts", Icons.Outlined.Notifications)
    )
    NavigationBar(containerColor = Color.White) {
        items.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selected == index,
                onClick = { onSelect(index) },
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label, fontSize = 11.sp) },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = Yellow,
                    selectedIconColor = Color.Black,
                    selectedTextColor = Color.Black
                )
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AdminUsersPreview() {
    MaterialTheme { AdminUsersScreen() }
}