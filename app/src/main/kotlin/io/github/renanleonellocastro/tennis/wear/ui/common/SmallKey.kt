package io.github.renanleonellocastro.tennis.wear.ui.common

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.ChipDefaults
import androidx.wear.compose.material.CompactChip
import androidx.wear.compose.material.Text

/** A small button at the edge of a busy screen, such as FAULT under the score. */
@Composable
fun SmallKey(label: String, onClick: () -> Unit, isPrimary: Boolean = false) {
    val colors = if (isPrimary) ChipDefaults.primaryChipColors() else ChipDefaults.secondaryChipColors()
    CompactChip(onClick = onClick, label = { Text(label, fontSize = 11.sp) }, colors = colors)
}
