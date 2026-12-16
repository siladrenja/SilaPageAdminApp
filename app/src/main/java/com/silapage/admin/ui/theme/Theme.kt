package com.silapage.admin.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = SilaBlue,
    onPrimary = Color.White,
    primaryContainer = SilaBluePale,
    onPrimaryContainer = SilaBlueDark,
    background = Mist,
    surface = Color.White,
    surfaceContainer = Color.White,
    onBackground = Ink,
    onSurface = Ink,
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF9AC7FF),
    onPrimary = Color(0xFF00325E),
    primaryContainer = Color(0xFF164C7C),
    onPrimaryContainer = Color(0xFFD8E9FF),
)

@Composable
fun SilaPageAdminTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography(),
        content = content,
    )
}

