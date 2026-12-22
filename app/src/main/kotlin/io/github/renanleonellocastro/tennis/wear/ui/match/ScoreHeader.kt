package io.github.renanleonellocastro.tennis.wear.ui.match

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.renanleonellocastro.tennis.wear.ui.common.SmallKey
import androidx.wear.compose.material.Text
import io.github.renanleonellocastro.tennis.core.app.MatchActions
import io.github.renanleonellocastro.tennis.core.flow.Scoreboard
import io.github.renanleonellocastro.tennis.wear.R
import io.github.renanleonellocastro.tennis.wear.ui.common.TennisColors

/** The top of the score: the menu button, the score of the sets and the clock. */
@Composable
fun ScoreHeader(board: Scoreboard, play: MatchActions) {
    Column(Modifier.fillMaxWidth().padding(top = 8.dp), verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.CenterHorizontally) {
        SmallKey(stringResource(R.string.key_more), play::openMenu)
        Text(board.setScore, color = TennisColors.Text, fontSize = 14.sp)
        MatchClock(play)
    }
}
