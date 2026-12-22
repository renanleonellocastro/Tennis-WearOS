package io.github.renanleonellocastro.tennis.core.model

/**
 * The two players of a singles match. Every score, flag and statistic is
 * indexed by these ids, and the serve rotation is an ordered turn over them.
 */
object Player {
    const val NONE = -1
    const val ME = 0
    const val OPPONENT = 1
    const val COUNT = 2

    fun opponentOf(player: Int): Int = OPPONENT - player
}
