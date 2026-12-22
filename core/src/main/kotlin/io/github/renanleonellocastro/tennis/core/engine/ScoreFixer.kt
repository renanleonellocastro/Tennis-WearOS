package io.github.renanleonellocastro.tennis.core.engine

import io.github.renanleonellocastro.tennis.core.model.Ending

/**
 * Corrections beyond undoing the last entry. Each one only cuts the end of the
 * log or appends plain points to it, so the score is still derived from the log.
 */
class ScoreFixer(private val engine: MatchEngine) {
    /** Removes the game in progress, or the one before it when it has no entry yet. False on an empty log. */
    fun undoGame(): Boolean = engine.truncate(engine.gameStart())

    /** Gives the game in progress to a player with plain points until it closes. False when the match is over. */
    fun awardGame(player: Int, stamp: EntryStamp): Boolean {
        val games = engine.state.gamesPlayed()
        var isLogged = false
        while (engine.state.gamesPlayed() == games && engine.point(player, Ending.NONE, stamp)) {
            isLogged = true
        }
        return isLogged
    }
}
