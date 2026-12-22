package io.github.renanleonellocastro.tennis.wear.ui.common

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.style.TextAlign
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Text

/** The title on top of a list. */
@Composable
fun ListTitle(text: String) {
    Text(text = text, color = TennisColors.Ball, style = MaterialTheme.typography.title3, textAlign = TextAlign.Center)
}
