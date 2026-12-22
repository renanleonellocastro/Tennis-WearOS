package io.github.renanleonellocastro.tennis.core.engine

import io.github.renanleonellocastro.tennis.core.model.MatchConfig
import io.github.renanleonellocastro.tennis.core.model.Player

/** Works out the rules of the next game from the games and sets so far. */
class GameRuleBook(private val config: MatchConfig) {
    fun rulesFor(games: IntArray, sets: IntArray): GameRules {
        if (isMatchTieBreak(sets)) {
            return GameRules(isTieBreak = true, target = config.format.matchTieBreakPoints, margin = TWO_CLEAR)
        }
        val gamesAll = config.format.gamesPerSet
        if (games[Player.ME] == gamesAll && games[Player.OPPONENT] == gamesAll) {
            return GameRules(isTieBreak = true, target = config.format.tieBreakPoints, margin = TWO_CLEAR)
        }
        return GameRules(isTieBreak = false, target = REGULAR_GAME_POINTS, margin = config.gameWinMargin)
    }

    private fun isMatchTieBreak(sets: IntArray): Boolean {
        val setsBeforeDecider = config.format.setsToWin - 1
        return config.format.matchTieBreakPoints > 0 && sets.all { it == setsBeforeDecider }
    }

    private companion object {
        const val TWO_CLEAR = 2
        const val REGULAR_GAME_POINTS = 4
    }
}
