package io.github.renanleonellocastro.tennis.wear.ui.common

import androidx.compose.runtime.Composable
import androidx.wear.compose.material.Colors
import androidx.wear.compose.material.MaterialTheme

/** The Wear OS material theme with the colors of the app. */
@Composable
fun TennisTheme(content: @Composable () -> Unit) {
    val colors = Colors(primary = TennisColors.Ball, onPrimary = TennisColors.Court, secondary = TennisColors.Court)
    MaterialTheme(colors = colors, content = content)
}
