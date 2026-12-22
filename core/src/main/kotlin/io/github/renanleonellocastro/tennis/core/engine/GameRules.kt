package io.github.renanleonellocastro.tennis.core.engine

/** The rules of one game, worked out once when it starts: is it a tie break, its target and its margin. */
data class GameRules(val isTieBreak: Boolean, val target: Int, val margin: Int) {
    fun isWonWith(points: Int, lead: Int): Boolean = points >= target && lead >= margin
}
