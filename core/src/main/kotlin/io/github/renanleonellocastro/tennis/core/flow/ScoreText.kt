package io.github.renanleonellocastro.tennis.core.flow

import io.github.renanleonellocastro.tennis.core.engine.FinishedSet
import io.github.renanleonellocastro.tennis.core.engine.MatchState
import io.github.renanleonellocastro.tennis.core.model.Player

/**
 * The score as a scoreboard writes it, as the final_score of the activity file:
 * the closed sets, with the tie break points, then the games of an open set.
 * For example 7-6(7-5) 6-3, or 6-4 2-1 for a match still being played.
 */
object ScoreText {
    fun of(state: MatchState): String {
        val sets = state.finishedSets.map(::setText)
        return (if (hasOpenSet(state)) sets + openSetText(state) else sets).joinToString(" ")
    }

    private fun setText(set: FinishedSet): String {
        val games = "${set.games[Player.ME]}-${set.games[Player.OPPONENT]}"
        val tieBreak = set.tieBreakPoints(Player.ME)?.let { "($it-${set.tieBreakPoints(Player.OPPONENT)})" }
        return games + tieBreak.orEmpty()
    }

    private fun openSetText(state: MatchState): String = "${state.games(Player.ME)}-${state.games(Player.OPPONENT)}"

    private fun hasOpenSet(state: MatchState): Boolean {
        val hasPlayed = state.games(Player.ME) + state.games(Player.OPPONENT) + state.points(Player.ME) + state.points(Player.OPPONENT) > 0
        return !state.isFinished && (hasPlayed || state.finishedSets.isEmpty())
    }
}
