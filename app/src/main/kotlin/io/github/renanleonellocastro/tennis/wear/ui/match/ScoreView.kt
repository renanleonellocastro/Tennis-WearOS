package io.github.renanleonellocastro.tennis.wear.ui.match

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import io.github.renanleonellocastro.tennis.core.app.MatchActions

/** The score: tap your half or the opponent's half to give the point; the mini court sits between the two. */
@Composable
fun ScoreView(play: MatchActions) {
    val board = play.scoreboard
    Box(Modifier.fillMaxSize()) {
        ScoreHalves(board, play)
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CourtView(board.court) }
        ScoreHeader(board, play)
        MatchControls(board, play)
        NoticeBanner(play.notice, play.noticeSerial)
    }
}
