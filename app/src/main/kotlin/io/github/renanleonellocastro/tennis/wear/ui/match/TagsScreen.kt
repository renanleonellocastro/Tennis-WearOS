package io.github.renanleonellocastro.tennis.wear.ui.match

import androidx.compose.runtime.Composable
import io.github.renanleonellocastro.tennis.core.app.FinalActions
import io.github.renanleonellocastro.tennis.wear.R
import io.github.renanleonellocastro.tennis.wear.ui.common.ChipList
import io.github.renanleonellocastro.tennis.wear.ui.common.ChipRow
import io.github.renanleonellocastro.tennis.wear.ui.common.Labels
import io.github.renanleonellocastro.tennis.wear.ui.common.ScreenFrame

/** Tags the match before it is saved: surface and type, both optional. */
@Composable
fun TagsScreen(final: FinalActions) {
    val rows = listOf(
        ChipRow(R.string.final_save, final::confirmSave, isPrimary = true),
        ChipRow(R.string.tag_surface, final::nextSurface, Labels.surface(final.tags.surface)),
        ChipRow(R.string.tag_kind, final::nextKind, Labels.kind(final.tags.kind)),
    )
    ScreenFrame(onBack = final::backToFinal) { ChipList(rows) }
}
