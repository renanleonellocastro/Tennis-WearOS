package io.github.renanleonellocastro.tennis.core.app

import io.github.renanleonellocastro.tennis.core.flow.Notice
import io.github.renanleonellocastro.tennis.core.flow.PointInput
import io.github.renanleonellocastro.tennis.core.flow.PointStep
import io.github.renanleonellocastro.tennis.core.flow.Scoreboard
import io.github.renanleonellocastro.tennis.core.flow.Tone
import io.github.renanleonellocastro.tennis.core.session.MatchSession

/**
 * The match screen: a point for either player, a serve fault, undo and the
 * steps of a detailed point. While paused, a press only ends the pause, with a buzz.
 */
class MatchActions(private val state: AppState, private val session: MatchSession, private val input: PointInput) {
    val scoreboard: Scoreboard get() = Scoreboard.of(session.engine.state)
    val step: PointStep get() = input.step
    val isPaused: Boolean get() = session.isPaused
    val timerSeconds: Int get() = session.recorder.clock.timerSeconds()
    val heartRate: Int? get() = session.recorder.heartRate

    /** The notice of the newest entry, shown for a moment by the screen. */
    var notice: Notice? = null
        private set

    /** Counts the notices, so the screen shows the same notice again when it repeats. */
    var noticeSerial: Int = 0
        private set

    /** The points of a player in the player's color, or amber while paused. */
    fun pointsTone(player: Int): Tone = if (isPaused) Tone.PAUSED else Tone.of(player)

    fun pointFor(player: Int) = unlessPaused { logged(input.pointFor(player)) }

    fun fault() = unlessPaused { logged(session.fault()) }

    fun chooseEnding(ending: Int) = logged(input.chooseEnding(ending))

    fun chooseOutSide(side: Int) = logged(input.chooseOutSide(side))

    /** Back leaves a step of a detailed point first; on the score it undoes the last entry. */
    fun back() {
        if (step != PointStep.Idle) {
            input.back()
            state.show(Screen.Match)
        } else if (!isPaused && session.undo()) {
            announce(Notice.UNDO)
        }
    }

    fun openMenu() = state.show(Screen.MatchMenu)

    fun resume() {
        session.resume()
        state.ports.exercise.resume()
        state.show(Screen.Match)
    }

    /** Stops the clock and the exercise at the end of the match and shows the final score. */
    fun finish() {
        session.pause()
        state.ports.exercise.pause()
        state.show(Screen.Final)
    }

    /** Buzzes for the entry and shows its notice; the last point of the match opens the final score. */
    fun logged(outcome: Int?) {
        val notice = outcome?.let { Notice.of(it, session.engine.state) }
        if (notice == Notice.MATCH_OVER) {
            state.ports.haptics.buzz(notice)
            finish()
        } else {
            notice?.let(::announce) ?: state.show(Screen.Match)
        }
    }

    /** A score fix that worked says so with the game notice and buzz; one that did nothing only goes back to the score. */
    fun fixed(isDone: Boolean) = if (isDone) announce(Notice.GAME) else state.show(Screen.Match)

    private fun announce(notice: Notice) {
        this.notice = notice
        noticeSerial++
        state.ports.haptics.buzz(notice)
        state.show(Screen.Match)
    }

    private fun unlessPaused(action: () -> Unit) = if (isPaused) wake() else action()

    /** The game buzz tells the player that the press ended the pause and logged nothing. */
    private fun wake() {
        state.ports.haptics.buzz(Notice.GAME)
        resume()
    }
}
