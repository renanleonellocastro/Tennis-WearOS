package io.github.renanleonellocastro.tennis.wear.ui.match

import androidx.compose.runtime.Composable
import io.github.renanleonellocastro.tennis.core.app.MatchMenuActions
import io.github.renanleonellocastro.tennis.wear.R
import io.github.renanleonellocastro.tennis.wear.ui.common.ChipList
import io.github.renanleonellocastro.tennis.wear.ui.common.ChipRow
import io.github.renanleonellocastro.tennis.wear.ui.common.ScreenFrame

/** The match menu: pause or resume, fix the score, end the match. */
@Composable
fun MatchMenuScreen(menu: MatchMenuActions) {
    val pause = if (menu.isPaused) R.string.match_menu_resume else R.string.match_menu_pause
    val rows = listOf(
        ChipRow(pause, menu::togglePause, isPrimary = true),
        ChipRow(R.string.match_menu_fix, menu::openFixScore),
        ChipRow(R.string.match_menu_end, menu::askEnd),
    )
    ScreenFrame(onBack = menu::back) { ChipList(rows) }
}
