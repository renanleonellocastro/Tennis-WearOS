package io.github.renanleonellocastro.tennis.core.model

/**
 * The match presets, with the codes of the activity file. A set reaches its tie
 * break at gamesPerSet games all, so zero games means the set is only a tie
 * break; zero match tie break points means the deciding set is a full set.
 */
enum class MatchFormat(
    val code: Int,
    val setsToWin: Int,
    val gamesPerSet: Int,
    val tieBreakPoints: Int,
    val matchTieBreakPoints: Int,
) {
    BEST_OF_3(code = 0, setsToWin = 2, gamesPerSet = 6, tieBreakPoints = 7, matchTieBreakPoints = 0),
    BEST_OF_3_MATCH_TIE_BREAK(code = 1, setsToWin = 2, gamesPerSet = 6, tieBreakPoints = 7, matchTieBreakPoints = 10),
    ONE_SET(code = 2, setsToWin = 1, gamesPerSet = 6, tieBreakPoints = 7, matchTieBreakPoints = 0),
    PRO_SET(code = 3, setsToWin = 1, gamesPerSet = 8, tieBreakPoints = 7, matchTieBreakPoints = 0),
    TIE_BREAK_ONLY(code = 4, setsToWin = 1, gamesPerSet = 0, tieBreakPoints = 10, matchTieBreakPoints = 0),
}
