package io.github.renanleonellocastro.tennis.core.model

/** The rules of a match: the preset, the scoring of deuce and who serves first. */
data class MatchConfig(val format: MatchFormat, val isNoAdvantage: Boolean, val firstServer: Int) {
    /** Lead needed to win a regular game: one with the deciding point at deuce, two with advantage scoring. */
    val gameWinMargin: Int get() = if (isNoAdvantage) DECIDING_POINT_MARGIN else ADVANTAGE_MARGIN

    /** The player who serves a service turn: one game, or one point pair inside a tie break. */
    fun serverAt(serviceTurn: Int): Int = (firstServer + serviceTurn) % Player.COUNT

    private companion object {
        const val ADVANTAGE_MARGIN = 2
        const val DECIDING_POINT_MARGIN = 1
    }
}
