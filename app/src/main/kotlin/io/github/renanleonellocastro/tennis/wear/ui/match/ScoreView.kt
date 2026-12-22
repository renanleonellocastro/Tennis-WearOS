package io.github.renanleonellocastro.tennis.wear.ui.match

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import io.github.renanleonellocastro.tennis.core.app.MatchActions

/** The score: tap your half or the opponent's half to give the point. */
@Composable
fun ScoreView(play: MatchActions) {
    val board = play.scoreboard
    Box(Modifier.fillMaxSize()) {
        ScoreHalves(board, play::pointFor)
        ScoreHeader(board, play)
        MatchControls(board, play)
        NoticeBanner(play.notice, play.noticeSerial)
    }
}
