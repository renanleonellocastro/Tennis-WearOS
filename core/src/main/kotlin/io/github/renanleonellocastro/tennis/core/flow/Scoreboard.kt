package io.github.renanleonellocastro.tennis.core.flow

import io.github.renanleonellocastro.tennis.core.engine.CourtEnd
import io.github.renanleonellocastro.tennis.core.engine.MatchState
import io.github.renanleonellocastro.tennis.core.engine.ScoreDisplay
import io.github.renanleonellocastro.tennis.core.engine.ServeSide
import io.github.renanleonellocastro.tennis.core.model.Player

/** Everything the match screen draws, worked out from the state of the match. */
data class Scoreboard(
    val setScore: String,
    val points: List<String>,
    val server: Int,
    val isSecondServe: Boolean,
    val serveSide: ServeSide,
    val myEnd: CourtEnd,
    val court: MiniCourt,
    val pressure: PressureCall?,
    val isFinished: Boolean,
) {
    fun serveMark(player: Int): ServeMark = when {
        player != server -> ServeMark.NONE
        isSecondServe -> ServeMark.SECOND
        else -> ServeMark.FIRST
    }

    companion object {
        fun of(state: MatchState): Scoreboard = Scoreboard(
            setScore = ScoreText.of(state),
            points = listOf(Player.ME, Player.OPPONENT).map { ScoreDisplay.pointsText(state, it) },
            server = state.server,
            isSecondServe = state.isSecondServe,
            serveSide = state.serveSide,
            myEnd = state.endOf(Player.ME),
            court = MiniCourt.of(state),
            pressure = PressureCall.of(state),
            isFinished = state.isFinished,
        )
    }
}
