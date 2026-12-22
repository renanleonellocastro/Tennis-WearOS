package io.github.renanleonellocastro.tennis.core.app

import io.github.renanleonellocastro.tennis.core.session.MatchSession

/** The match menu: pause or resume, fix the score and end the match. */
class MatchMenuActions(private val state: AppState, private val session: MatchSession, private val match: MatchActions) {
    val isPaused: Boolean get() = session.isPaused

    fun togglePause() {
        if (isPaused) {
            match.resume()
            return
        }
        session.pause()
        state.ports.exercise.pause()
        state.show(Screen.Match)
    }

    fun openFixScore() = state.show(Screen.FixScore)

    fun undoGame() {
        session.undoGame()
        state.show(Screen.Match)
    }

    fun awardGame(player: Int) = match.logged(session.awardGame(player))

    fun askEnd() = state.show(Screen.ConfirmEnd)

    fun confirmEnd() = match.finish()

    fun back() = state.show(Screen.Match)
}
