package io.github.renanleonellocastro.tennis.wear.ui.practice

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.Text
import io.github.renanleonellocastro.tennis.core.app.PracticeActions
import io.github.renanleonellocastro.tennis.core.flow.ClockText
import io.github.renanleonellocastro.tennis.wear.R
import io.github.renanleonellocastro.tennis.wear.ui.common.SmallKey
import io.github.renanleonellocastro.tennis.wear.ui.common.TennisColors
import io.github.renanleonellocastro.tennis.wear.ui.common.EverySecond

/** The top of the practice: the menu button, the block and the clock. */
@Composable
fun PracticeHeader(practice: PracticeActions) {
    Column(Modifier.fillMaxWidth().padding(top = 8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        SmallKey(stringResource(R.string.key_more), practice::openMenu)
        Text(stringResource(R.string.practice_block) + " " + practice.blockNumber, color = TennisColors.Text, fontSize = 14.sp)
        EverySecond {
            val clock = if (practice.isPaused) stringResource(R.string.paused) else ClockText.of(practice.timerSeconds)
            val heart = practice.heartRate?.let { " ♥$it" }.orEmpty()
            Text(clock + heart, color = if (practice.isPaused) TennisColors.Alert else TennisColors.Muted, fontSize = 12.sp)
        }
    }
}
