package com.example.lockinkashyabi.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lockinkashyabi.ui.theme.LockInColors

data class Track(val title: String, val genre: String, val mood: String)

private val sampleTracks = listOf(
    Track("Midnight Notes", "Lo-Fi", "Calm"),
    Track("Rainy Library", "Ambient", "Focus"),
    Track("Gentle Etude", "Classical", "Calm"),
    Track("Deep Work", "Electronic", "Focus"),
    Track("Slow Sunrise", "Lo-Fi", "Chill")
)

@Composable
fun StudyMusicScreen(
    onBack: () -> Unit,
    onSelectTab: (Int) -> Unit = {}
) {
    var query by remember { mutableStateOf("") }
    var filter by remember { mutableStateOf("All") }
    var playing by remember { mutableStateOf(sampleTracks.first()) }
    var isPlaying by remember { mutableStateOf(true) }
    val favourites = remember { mutableStateListOf<String>() }

    val visible = sampleTracks.filter {
        (filter == "All" || it.genre.equals(filter, true) || it.mood.equals(filter, true)) &&
            (query.isBlank() || it.title.contains(query, true) || it.genre.contains(query, true) || it.mood.contains(query, true))
    }

    Column(
        Modifier
            .fillMaxSize()
            .background(LockInColors.Background)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        ScreenHeader("Study Music", onBack)
        SearchField(query, { query = it }, "Search songs, genre or mood")
        Spacer(Modifier.height(12.dp))
        FilterChipRow(listOf("All", "Lo-Fi", "Classical", "Calm", "Focus"), filter) { filter = it }
        Spacer(Modifier.height(12.dp))

        // Tracks Card Container matching design in image
        Card(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 20.dp),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = LockInColors.Card),
            border = BorderStroke(1.dp, LockInColors.Border),
            elevation = CardDefaults.cardElevation(0.dp)
        ) {
            LazyColumn(
                contentPadding = PaddingValues(vertical = 6.dp),
                verticalArrangement = Arrangement.spacedBy(0.dp)
            ) {
                itemsIndexed(visible, key = { _, track -> track.title }) { index, track ->
                    val badgeColor = if (index % 2 == 0) LockInColors.Yellow else LockInColors.Blue
                    val fav = track.title in favourites

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { playing = track; isPlaying = true }
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            Modifier
                                .size(38.dp)
                                .background(badgeColor, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Filled.MusicNote,
                                contentDescription = null,
                                tint = LockInColors.Brown,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(
                                track.title,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = LockInColors.Brown
                            )
                            Spacer(Modifier.height(2.dp))
                            Text(
                                "${track.genre} · ${track.mood}",
                                fontSize = 11.sp,
                                color = LockInColors.Muted
                            )
                        }
                        IconButton(onClick = {
                            if (fav) favourites.remove(track.title) else favourites.add(track.title)
                        }) {
                            Icon(
                                if (fav) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                                contentDescription = "Favourite",
                                tint = if (fav) LockInColors.RedText else LockInColors.Brown,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    if (index < visible.lastIndex) {
                        HorizontalDivider(
                            modifier = Modifier.padding(horizontal = 14.dp),
                            color = LockInColors.Border.copy(alpha = 0.5f),
                            thickness = 0.5.dp
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(10.dp))

        // Now playing bar matching design
        Box(
            modifier = Modifier.padding(horizontal = 20.dp)
        ) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                color = LockInColors.Brown
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        Modifier
                            .size(36.dp)
                            .background(LockInColors.Yellow, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Filled.MusicNote,
                            contentDescription = null,
                            tint = LockInColors.Brown,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(
                            playing.title,
                            color = Color.White,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "${playing.genre} · ${playing.mood}",
                            color = Color.White.copy(alpha = 0.7f),
                            fontSize = 11.sp
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(Color.White)
                            .clickable { isPlaying = !isPlaying },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                            contentDescription = if (isPlaying) "Pause" else "Play",
                            tint = LockInColors.Brown,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }

        LockInBottomBar(selectedIndex = 4, onSelectIndex = onSelectTab)
    }
}

@Preview(showBackground = true)
@Composable
private fun StudyMusicPreview() {
    MaterialTheme {
        StudyMusicScreen(onBack = {})
    }
}
