package org.hoid.milemark.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color as ComposeColor
import androidx.compose.ui.unit.sp

@Composable
fun MilemarkTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = darkColorScheme(
        primary = Color.blue,
        onPrimary = ComposeColor(0xFFFFFFFF),
        primaryContainer = Color.navyRaised,
        onPrimaryContainer = Color.text,
        secondary = Color.blue,
        onSecondary = ComposeColor(0xFFFFFFFF),
        secondaryContainer = Color.navyDeep,
        onSecondaryContainer = Color.text,
        tertiary = Color.orange,
        onTertiary = ComposeColor(0xFFFFFFFF),
        background = Color.ground,
        onBackground = Color.text,
        surface = Color.navy,
        onSurface = Color.text,
        surfaceVariant = Color.navyDeep,
        onSurfaceVariant = Color.textMuted,
        error = Color.orange,
        onError = ComposeColor(0xFFFFFFFF),
        outline = Color.line,
        outlineVariant = Color.line,
        surfaceTint = Color.blue,
    )
    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
