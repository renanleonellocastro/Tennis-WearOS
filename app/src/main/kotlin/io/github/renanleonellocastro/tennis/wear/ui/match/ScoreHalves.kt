package io.github.renanleonellocastro.tennis.wear.ui.match

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import io.github.renanleonellocastro.tennis.core.app.MatchActions
import io.github.renanleonellocastro.tennis.core.flow.Scoreboard
import io.github.renanleonellocastro.tennis.core.model.Player
import io.github.renanleonellocastro.tennis.wear.ui.common.HalfButton
import io.github.renanleonellocastro.tennis.wear.ui.common.Labels
import io.github.renanleonellocastro.tennis.wear.ui.common.TennisColors

/** Me on the left, the opponent on the right, side by side: each half is the button of its point. */
@Composable
fun ScoreHalves(board: Scoreboard, play: MatchActions) {
    Row(Modifier.fillMaxSize()) {
        listOf(Player.ME, Player.OPPONENT).forEach { player ->
            val label = stringResource(Labels.shortPlayer(player))
            HalfButton(label, { play.pointFor(player) }) {
                PlayerScore(label, board.points[player], board.serveMark(player), TennisColors.of(play.pointsTone(player)))
            }
        }
    }
}
