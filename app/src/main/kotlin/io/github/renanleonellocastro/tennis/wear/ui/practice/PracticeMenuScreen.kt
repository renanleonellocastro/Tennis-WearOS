package io.github.renanleonellocastro.tennis.wear.ui.practice

import androidx.compose.runtime.Composable
import io.github.renanleonellocastro.tennis.core.app.PracticeActions
import io.github.renanleonellocastro.tennis.wear.R
import io.github.renanleonellocastro.tennis.wear.ui.common.ChipList
import io.github.renanleonellocastro.tennis.wear.ui.common.ChipRow
import io.github.renanleonellocastro.tennis.wear.ui.common.ScreenFrame

/** The practice menu: pause or resume, and end the practice. */
@Composable
fun PracticeMenuScreen(practice: PracticeActions) {
    val pause = if (practice.isPaused) R.string.match_menu_resume else R.string.match_menu_pause
    val rows = listOf(ChipRow(pause, practice::togglePause, isPrimary = true), ChipRow(R.string.practice_menu_end, practice::end))
    ScreenFrame(onBack = practice::backToPractice) { ChipList(rows) }
}
