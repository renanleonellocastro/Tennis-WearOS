package io.github.renanleonellocastro.tennis.wear.ui.common

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource

/** A list of buttons, with optional lines of text above them. */
@Composable
fun ChipList(rows: List<ChipRow>, title: String? = null, lines: List<String> = emptyList()) {
    TennisList(title = title) {
        items(lines.size) { index -> InfoLine(lines[index]) }
        items(rows.size) { index ->
            val row = rows[index]
            OptionChip(stringResource(row.label), row.onClick, row.value?.let { stringResource(it) }, row.isPrimary)
        }
    }
}
