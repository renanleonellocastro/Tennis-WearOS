package io.github.renanleonellocastro.tennis.core.engine

import kotlin.math.abs

/** A set that is over: the games of each player and the points of each player in its last game. */
data class FinishedSet(val games: List<Int>, val lastGamePoints: List<Int>) {
    val isDecidedByTieBreak: Boolean get() = abs(games[0] - games[1]) < TWO_CLEAR

    /** The points of the tie break that decided the set, or null when it was won by two clear games. */
    fun tieBreakPoints(player: Int): Int? = if (isDecidedByTieBreak) lastGamePoints[player] else null

    private companion object {
        const val TWO_CLEAR = 2
    }
}
