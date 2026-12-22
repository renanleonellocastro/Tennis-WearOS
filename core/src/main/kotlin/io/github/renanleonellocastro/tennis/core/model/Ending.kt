package io.github.renanleonellocastro.tennis.core.model

/** How a point ended, logged in detailed mode only. The codes are the ones of the activity file. */
object Ending {
    const val NONE = 0
    const val WINNER = 1
    const val ACE = 2
    const val ERROR_NET = 3
    const val ERROR_OUT = 4

    fun isError(ending: Int): Boolean = ending == ERROR_NET || ending == ERROR_OUT

    /** The player who hit the last ball: the winner for a winner or an ace, the other player for an error. */
    fun authorOf(ending: Int, winner: Int): Int = if (isError(ending)) Player.opponentOf(winner) else winner
}
