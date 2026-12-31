package com.example.lockinkashyabi.ui.`LockIn-Study-Tracker`.ui.theme.pages
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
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

private val MusicBg = Color(0xFFB9B3EE)
private val HeartRed = Color(0xFFF47F7F)
private val Ink = Color(0xFF111111)
private val Muted = Color(0xFF7A7A85)
private val NavSelected = Color(0xFFD5D0F5)

data class Song(
    val title: String,
    val subtitle: String,
    val color: Color,
    val liked: Boolean
)

private val sampleSongs = listOf(
    Song("Midnight Notes", "Lo-fi · Calm", Color(0xFFF8D96B), true),
    Song("Rainy Library", "Ambient · Focus", Color(0xFFA8E6D6), true),
    Song("Gentle Etude", "Classical · Calm", Color(0xFFF5B5DC), false),
    Song("Deep Work", "Electronic · Focus", Color(0xFFB9C9F2), false),
    Song("Slow Sunrise", "Lo-fi · Chill", Color(0xFFFAD7BC), true)
)

/* ------------------------- Shared components ------------------------- */

@Composable
fun CircleIconButton(
    icon: ImageVector,
    contentDescription: String,
    background: Color,
    tint: Color,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(background)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(icon, contentDescription, tint = tint, modifier = Modifier.size(22.dp))
    }
}

@Composable
fun ScreenHeader(
    title: String,
    onBack: () -> Unit,
    onAction: (() -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        CircleIconButton(Icons.Default.ArrowBackIosNew, "Back", Color.White, Ink, onBack)
        Spacer(Modifier.width(12.dp))
        Text(
            text = title,
            fontSize = 26.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Ink,
            modifier = Modifier.weight(1f)
        )
        if (onAction != null) {
            CircleIconButton(Icons.Default.Add, "Add", Ink, Color.White, onAction)
        }
    }
}

@Composable
fun SearchBar(hint: String, value: String, onValueChange: (String) -> Unit) {
    Surface(
        shape = RoundedCornerShape(50),
        color = Color.White,
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .height(52.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Search, null, tint = Muted, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(12.dp))
            TextField(
                value = value,
                onValueChange = onValueChange,
                placeholder = { Text(hint, color = Muted, fontSize = 14.sp) },
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun FilterChips(options: List<String>, selected: String, onSelect: (String) -> Unit) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(options) { option ->
            val isSelected = option == selected
            Surface(
                shape = RoundedCornerShape(50),
                color = if (isSelected) Ink else Color.White,
                modifier = Modifier.clickable { onSelect(option) }
            ) {
                Text(
                    text = option,
                    color = if (isSelected) Color.White else Ink,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
        }
    }
}

@Composable
fun BottomNavBar(selectedIndex: Int, onSelect: (Int) -> Unit) {
    val items = listOf(
        Icons.Outlined.Home,
        Icons.Outlined.Schedule,
        Icons.Outlined.CheckBox,
        Icons.Outlined.BarChart,
        Icons.Outlined.GridView
    )
    Surface(
        shape = RoundedCornerShape(50),
        color = Color.White,
        shadowElevation = 10.dp
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEachIndexed { index, icon ->
                Box(
                    modifier = Modifier
                        .size(width = 52.dp, height = 44.dp)
                        .clip(CircleShape)
                        .background(if (index == selectedIndex) NavSelected else Color.Transparent)
                        .clickable { onSelect(index) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, null, tint = Ink, modifier = Modifier.size(22.dp))
                }
            }
        }
    }
}

/* --------------------------- Study Music --------------------------- */

@Composable
fun SongRow(song: Song, onToggleLike: () -> Unit, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(48.dp).clip(RoundedCornerShape(14.dp)).background(song.color),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.MusicNote, null, tint = Ink)
        }
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(song.title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Ink)
            Text(song.subtitle, fontSize = 12.sp, color = Muted)
        }
        IconButton(onClick = onToggleLike) {
            Icon(
                imageVector = if (song.liked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                contentDescription = "Like",
                tint = if (song.liked) HeartRed else Muted,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
fun NowPlayingBar(song: Song, isPlaying: Boolean, onToggle: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(50),
        color = Ink,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier.size(44.dp).clip(RoundedCornerShape(14.dp)).background(song.color),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.MusicNote, null, tint = Ink, modifier = Modifier.size(22.dp))
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(song.title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                Text(song.subtitle, color = Color(0xFFBBBBC4), fontSize = 11.sp)
            }
            CircleIconButton(
                icon = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                contentDescription = if (isPlaying) "Pause" else "Play",
                background = Color.White,
                tint = Ink,
                onClick = onToggle
            )
        }
    }
}

@Composable
fun StudyMusicScreen(
    onBack: () -> Unit = {},
    selectedTab: Int = 4,
    onTabSelect: (Int) -> Unit = {}
) {
    var query by remember { mutableStateOf("") }
    var filter by remember { mutableStateOf("All") }
    val songs = remember { mutableStateListOf(*sampleSongs.toTypedArray()) }
    var current by remember { mutableStateOf(songs.first()) }
    var isPlaying by remember { mutableStateOf(true) }

    val visible = songs.filter {
        (filter == "All" || it.subtitle.contains(filter, true)) &&
                (query.isBlank() || it.title.contains(query, true) || it.subtitle.contains(query, true))
    }

    Box(Modifier.fillMaxSize().background(MusicBg)) {
        Column(Modifier.fillMaxSize().statusBarsPadding()) {
            ScreenHeader("Study Music", onBack)
            Spacer(Modifier.height(8.dp))
            SearchBar("Search songs, genre or mood", query) { query = it }
            Spacer(Modifier.height(12.dp))
            FilterChips(listOf("All", "Lo-fi", "Classical", "Calm", "Focus"), filter) { filter = it }
            Spacer(Modifier.height(12.dp))

            Card(
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.padding(horizontal = 16.dp).fillMaxWidth()
            ) {
                Column(Modifier.padding(horizontal = 14.dp, vertical = 6.dp)) {
                    visible.forEach { song ->
                        SongRow(
                            song = song,
                            onToggleLike = {
                                val i = songs.indexOfFirst { it.title == song.title }
                                songs[i] = song.copy(liked = !song.liked)
                            },
                            onClick = { current = song; isPlaying = true }
                        )
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            Box(Modifier.padding(horizontal = 16.dp)) {
                NowPlayingBar(current, isPlaying) { isPlaying = !isPlaying }
            }
        }
        Box(
            Modifier.align(Alignment.BottomCenter).navigationBarsPadding().padding(bottom = 16.dp)
        ) { BottomNavBar(selectedTab, onTabSelect) }
    }
}


@Preview(showBackground = true, heightDp = 780, widthDp = 380)
@Composable
private fun MusicPreview() = MaterialTheme { StudyMusicScreen() }
