package io.github.renanleonellocastro.tennis.wear.ui.match

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import io.github.renanleonellocastro.tennis.core.app.FinalActions
import io.github.renanleonellocastro.tennis.core.flow.ClockText
import io.github.renanleonellocastro.tennis.core.model.Player
import io.github.renanleonellocastro.tennis.wear.R
import io.github.renanleonellocastro.tennis.wear.ui.common.ChipList
import io.github.renanleonellocastro.tennis.wear.ui.common.ChipRow
import io.github.renanleonellocastro.tennis.wear.ui.common.ScreenFrame

private val RESULTS = mapOf(Player.ME to R.string.final_you_won, Player.OPPONENT to R.string.final_you_lost)

/** The final score: save, read the statistics or discard. Back returns to the match. */
@Composable
fun FinalScreen(final: FinalActions) {
    val title = stringResource(RESULTS[final.winner] ?: R.string.final_match_ended)
    val rows = listOf(
        ChipRow(R.string.final_save, final::save, isPrimary = true),
        ChipRow(R.string.final_report, final::openReport),
        ChipRow(R.string.final_discard, final::askDiscard),
    )
    ScreenFrame(onBack = final::backToMatch) { ChipList(rows, title, listOf(final.score, ClockText.of(final.timerSeconds))) }
}
