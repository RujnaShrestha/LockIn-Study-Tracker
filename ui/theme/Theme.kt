package com.example.lockin_safalta.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LockColorScheme = lightColorScheme(
    primary = LockBrown,
    onPrimary = Color.White,
    primaryContainer = LockYellow,
    onPrimaryContainer = LockInk,
    secondary = LockYellow,
    onSecondary = LockInk,
    tertiary = LockBlue,
    onTertiary = LockInk,
    background = LockBg,
    onBackground = LockInk,
    surface = Color.White,
    onSurface = LockInk,
    surfaceVariant = LockBeige,
    onSurfaceVariant = LockMuted,
    outline = LockBorder,
    errorContainer = LockPink,
    onErrorContainer = LockRed
)

@Suppress("UNUSED_PARAMETER")
@Composable
fun LockinsafaltaTheme(
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LockColorScheme,
        typography = Typography,
        content = content
    )
}