package com.example.channapatnanammapride.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ColorScheme = lightColorScheme(
    primary = NeoPink,
    onPrimary = Color.White,
    secondary = DarkNavy,
    onSecondary = Color.White,
    background = SoftCream,
    surface = Color.White,
    onBackground = NeoBlack,
    onSurface = NeoBlack
)

@Composable
fun ChannapatnaTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ColorScheme,
        content = content
    )
}
