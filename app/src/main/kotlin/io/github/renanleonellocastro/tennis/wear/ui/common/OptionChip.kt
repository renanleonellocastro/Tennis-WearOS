package io.github.renanleonellocastro.tennis.wear.ui.common

import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.wear.compose.material.Chip
import androidx.wear.compose.material.ChipDefaults
import androidx.wear.compose.material.Text

/** A full width button of a list, with its current value under the label when it has one. */
@Composable
fun OptionChip(label: String, onClick: () -> Unit, value: String? = null, isPrimary: Boolean = false) {
    val colors = if (isPrimary) ChipDefaults.primaryChipColors() else ChipDefaults.secondaryChipColors()
    val secondary: (@Composable RowScope.() -> Unit)? = value?.let { text -> { Text(text, color = TennisColors.Muted) } }
    Chip(onClick = onClick, label = { Text(label) }, secondaryLabel = secondary, colors = colors, modifier = Modifier.fillMaxWidth())
}
