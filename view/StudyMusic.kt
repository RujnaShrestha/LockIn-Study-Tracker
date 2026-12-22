package com.example.lockinkashyabi.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lockinkashyabi.ui.theme.LockInColors

data class Track(val title: String, val genre: String, val mood: String)

private val sampleTracks = listOf(
    Track("Midnight Notes", "Lo-fi", "Calm"),
    Track("Rainy Library", "Ambient", "Focus"),
    Track("Gentle Etude", "Classical", "Calm"),
    Track("Deep Work", "Electronic", "Focus"),
    Track("Slow Sunrise", "Lo-fi", "Chill")
)

@Composable
fun StudyMusicScreen(onBack: () -> Unit) {
    var query by remember { mutableStateOf("") }
    var filter by remember { mutableStateOf("All") }
    var playing by remember { mutableStateOf(sampleTracks.first()) }
    var isPlaying by remember { mutableStateOf(true) }
    val favourites = remember { mutableStateListOf<String>() }

    val visible = sampleTracks.filter {
        (filter == "All" || it.genre == filter || it.mood == filter) &&
            (query.isBlank() || it.title.contains(query, true) || it.genre.contains(query, true) || it.mood.contains(query, true))
    }

    Column(
        Modifier.fillMaxSize().background(LockInColors.Background).statusBarsPadding().navigationBarsPadding()
    ) {
        ScreenHeader("Study Music", onBack)
        SearchField(query, { query = it }, "Search songs, genre or mood")
        Spacer(Modifier.height(12.dp))
        FilterChipRow(listOf("All", "Lo-fi", "Classical", "Calm", "Focus"), filter) { filter = it }
        Spacer(Modifier.height(12.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(visible, key = { it.title }) { track ->
                LockInCard(Modifier.clickable { playing = track; isPlaying = true }) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            Modifier.size(38.dp).background(
                                if (visible.indexOf(track) % 2 == 0) LockInColors.Yellow else LockInColors.Blue,
                                CircleShape
                            ),
                            contentAlignment = Alignment.Center
                        ) { Icon(Icons.Filled.MusicNote, null, tint = LockInColors.Brown, modifier = Modifier.size(18.dp)) }
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(track.title, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = LockInColors.Brown)
                            Text("${track.genre} · ${track.mood}", fontSize = 11.sp, color = LockInColors.Muted)
                        }
                        val fav = track.title in favourites
                        IconButton(onClick = { if (fav) favourites.remove(track.title) else favourites.add(track.title) }) {
                            Icon(
                                if (fav) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                                "Favourite",
                                tint = if (fav) LockInColors.RedText else LockInColors.Muted
                            )
                        }
                    }
                }
            }
        }

        // Now playing bar
        Row(
            Modifier
                .padding(horizontal = 20.dp, vertical = 14.dp)
                .fillMaxWidth()
                .background(LockInColors.Brown, RoundedCornerShape(18.dp))
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier.size(34.dp).background(LockInColors.Yellow, CircleShape),
                contentAlignment = Alignment.Center
            ) { Icon(Icons.Filled.MusicNote, null, tint = LockInColors.Brown, modifier = Modifier.size(16.dp)) }
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Text(playing.title, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                Text("${playing.genre} · ${playing.mood}", color = Color.White.copy(alpha = 0.7f), fontSize = 11.sp)
            }
            IconButton(onClick = { isPlaying = !isPlaying }) {
                Icon(
                    if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                    if (isPlaying) "Pause" else "Play",
                    tint = Color.White
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun StudyMusicPreview() {
    MaterialTheme {
        StudyMusicScreen(onBack = {})
    }
}
