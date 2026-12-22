package io.github.renanleonellocastro.tennis.wear.ui.practice

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import io.github.renanleonellocastro.tennis.core.app.PracticeActions
import io.github.renanleonellocastro.tennis.core.flow.ServeMark
import io.github.renanleonellocastro.tennis.wear.R
import io.github.renanleonellocastro.tennis.wear.ui.common.HalfButton
import io.github.renanleonellocastro.tennis.wear.ui.common.ScreenFrame
import io.github.renanleonellocastro.tennis.wear.ui.common.TennisColors
import io.github.renanleonellocastro.tennis.wear.ui.match.PlayerScore

/** Practice: tap the left half for a good shot, the right half for a miss. Back undoes. */
@Composable
fun PracticeScreen(practice: PracticeActions) {
    ScreenFrame(onBack = practice::undo) {
        Box(Modifier.fillMaxSize()) {
            PracticeHalves(practice)
            PracticeHeader(practice)
            PracticeControls(practice)
        }
    }
}

@Composable
private fun PracticeHalves(practice: PracticeActions) {
    val hit = stringResource(R.string.practice_hit)
    val miss = stringResource(R.string.practice_miss)
    Row(Modifier.fillMaxSize()) {
        HalfButton(hit, practice::hit) { PlayerScore(hit, practice.hits.toString(), ServeMark.NONE, TennisColors.Ball) }
        HalfButton(miss, practice::miss) { PlayerScore(miss, practice.misses.toString(), ServeMark.NONE, TennisColors.Text) }
    }
}
