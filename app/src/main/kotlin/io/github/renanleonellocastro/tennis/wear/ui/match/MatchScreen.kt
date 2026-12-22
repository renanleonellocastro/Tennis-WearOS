package io.github.renanleonellocastro.tennis.wear.ui.match

import androidx.compose.runtime.Composable
import io.github.renanleonellocastro.tennis.core.app.MatchActions
import io.github.renanleonellocastro.tennis.core.flow.PointStep
import io.github.renanleonellocastro.tennis.wear.ui.common.ScreenFrame

/** The match: the score, or the questions of a detailed point. Back undoes, or leaves a question. */
@Composable
fun MatchScreen(play: MatchActions) {
    ScreenFrame(onBack = play::back) {
        when (val step = play.step) {
            is PointStep.HowItEnded -> EndingPicker(step, play)
            is PointStep.WhereOut -> OutSidePicker(step, play)
            PointStep.Idle -> ScoreView(play)
        }
    }
}
