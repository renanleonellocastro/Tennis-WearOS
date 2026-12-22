package io.github.renanleonellocastro.tennis.core.engine

import io.github.renanleonellocastro.tennis.core.model.Player

/** The game points as the match screen shows them: 0, 15, 30, 40 and AD, or the plain count in a tie break. */
object ScoreDisplay {
    const val ADVANTAGE = "AD"
    private val CALLS = listOf("0", "15", "30", "40")
    private const val DEUCE_POINTS = 3

    fun pointsText(state: MatchState, player: Int): String {
        val points = state.points(player)
        if (state.isTieBreak) {
            return points.toString()
        }
        val lead = points - state.points(Player.opponentOf(player))
        return if (points > DEUCE_POINTS && lead > 0) ADVANTAGE else CALLS[minOf(points, DEUCE_POINTS)]
    }
}
