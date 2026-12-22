package io.github.renanleonellocastro.tennis.wear.ui.match

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import io.github.renanleonellocastro.tennis.core.app.MatchActions
import io.github.renanleonellocastro.tennis.core.flow.PointStep
import io.github.renanleonellocastro.tennis.wear.R
import io.github.renanleonellocastro.tennis.wear.ui.common.ChipList
import io.github.renanleonellocastro.tennis.wear.ui.common.ChipRow
import io.github.renanleonellocastro.tennis.wear.ui.common.Labels

/** How the point ended: out, net, winner and, when the winner served, ace; under each, who hit the last ball. */
@Composable
fun EndingPicker(step: PointStep.HowItEnded, play: MatchActions) {
    val title = stringResource(R.string.ending_title) + " " + stringResource(Labels.shortPlayer(step.winner))
    val rows = step.endings.map { ending -> ChipRow(Labels.ending(ending), { play.chooseEnding(ending) }, Labels.player(step.hitterOf(ending))) }
    ChipList(rows, title = title)
}
