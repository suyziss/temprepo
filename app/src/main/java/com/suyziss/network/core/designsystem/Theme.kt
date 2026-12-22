package com.suyziss.network.core.designsystem

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AmoledColors = darkColorScheme(
    primary = Color(0xFFB998DD),
    onPrimary = Color(0xFF241A2D),
    secondary = Color(0xFFF3E0F7),
    tertiary = Color(0xFF63589F),
    background = Color(0xFF000000),
    onBackground = Color(0xFFF5F3F7),
    surface = Color(0xFF101014),
    onSurface = Color(0xFFF5F3F7),
    surfaceVariant = Color(0xFF191720),
    onSurfaceVariant = Color(0xFFCAC3D0)
)

private val LightColors = lightColorScheme(
    primary = Color(0xFF63589F),
    secondary = Color(0xFF76558A),
    tertiary = Color(0xFF5B568B),
    background = Color(0xFFFAF8FC),
    surface = Color(0xFFFAF8FC),
    surfaceVariant = Color(0xFFF0ECF3)
)

@Composable
fun SuyzissTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) AmoledColors else LightColors,
        content = content
    )
}
