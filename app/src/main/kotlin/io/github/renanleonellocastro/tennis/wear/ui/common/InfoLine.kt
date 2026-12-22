package io.github.renanleonellocastro.tennis.wear.ui.common

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.style.TextAlign
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Text

/** A line of text inside a list, such as the final score. */
@Composable
fun InfoLine(text: String) {
    Text(text = text, color = TennisColors.Text, style = MaterialTheme.typography.body1, textAlign = TextAlign.Center)
}
