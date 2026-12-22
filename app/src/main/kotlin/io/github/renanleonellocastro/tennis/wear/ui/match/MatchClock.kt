package io.github.renanleonellocastro.tennis.wear.ui.match

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.Text
import io.github.renanleonellocastro.tennis.core.app.MatchActions
import io.github.renanleonellocastro.tennis.core.flow.ClockText
import io.github.renanleonellocastro.tennis.wear.R
import io.github.renanleonellocastro.tennis.wear.ui.common.TennisColors
import io.github.renanleonellocastro.tennis.wear.ui.common.EverySecond

/** The playing time and heart rate, or Paused. */
@Composable
fun MatchClock(play: MatchActions) = EverySecond {
    val heart = play.heartRate?.let { " ♥$it" }.orEmpty()
    val text = if (play.isPaused) stringResource(R.string.paused) else ClockText.of(play.timerSeconds) + heart
    Text(text, color = if (play.isPaused) TennisColors.Alert else TennisColors.Muted, fontSize = 12.sp)
}
