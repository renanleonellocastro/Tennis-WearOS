package io.github.renanleonellocastro.tennis.wear.ui.match

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import io.github.renanleonellocastro.tennis.core.app.MatchActions
import io.github.renanleonellocastro.tennis.core.flow.PointStep
import io.github.renanleonellocastro.tennis.core.model.OutSide
import io.github.renanleonellocastro.tennis.wear.R
import io.github.renanleonellocastro.tennis.wear.ui.common.ChipList
import io.github.renanleonellocastro.tennis.wear.ui.common.ChipRow
import io.github.renanleonellocastro.tennis.wear.ui.common.Labels

/** Where the ball went out, seen by the player who hit it, whom the title names. */
@Composable
fun OutSidePicker(step: PointStep.WhereOut, play: MatchActions) {
    val title = stringResource(R.string.ending_out) + " " + stringResource(Labels.player(step.hitter))
    ChipList(OutSide.CHOICES.map { side -> ChipRow(Labels.outSide(side), { play.chooseOutSide(side) }) }, title = title)
}
