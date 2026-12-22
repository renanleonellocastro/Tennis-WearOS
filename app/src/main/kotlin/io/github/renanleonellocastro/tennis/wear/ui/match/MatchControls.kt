package io.github.renanleonellocastro.tennis.wear.ui.match

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.Text
import io.github.renanleonellocastro.tennis.core.app.MatchActions
import io.github.renanleonellocastro.tennis.core.flow.Scoreboard
import io.github.renanleonellocastro.tennis.wear.R
import io.github.renanleonellocastro.tennis.wear.ui.common.Labels
import io.github.renanleonellocastro.tennis.wear.ui.common.SmallKey
import io.github.renanleonellocastro.tennis.wear.ui.common.TennisColors

/** The bottom of the score: what the next point decides, in the color of the player who holds it, undo and the serve fault. */
@Composable
fun MatchControls(board: Scoreboard, play: MatchActions) {
    Column(Modifier.fillMaxSize().padding(bottom = 10.dp), verticalArrangement = Arrangement.Bottom, horizontalAlignment = Alignment.CenterHorizontally) {
        PressureLine(board)
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            SmallKey(stringResource(R.string.key_undo), play::back)
            SmallKey(stringResource(R.string.key_fault), play::fault, isPrimary = !board.isSecondServe)
        }
    }
}

@Composable
private fun PressureLine(board: Scoreboard) {
    val call = board.pressure ?: return
    Text(stringResource(Labels.pressure(call.pressure)), color = TennisColors.of(call.tone), fontSize = 11.sp)
}
