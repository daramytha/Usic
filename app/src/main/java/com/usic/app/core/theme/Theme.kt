package com.usic.app.core.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val UsicColorScheme = darkColorScheme(
    primary = UsicPurple,
    secondary = UsicPink,
    background = UsicDeepBlack,
    surface = UsicCharcoal,
    onPrimary = UsicTextPrimary,
    onBackground = UsicTextPrimary,
    onSurface = UsicTextPrimary
)

@Composable
fun UsicTheme(content: @Composable () -> Unit) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = UsicDeepBlack.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }
    MaterialTheme(
        colorScheme = UsicColorScheme,
        typography = UsicTypography,
        content = content
    )
}
