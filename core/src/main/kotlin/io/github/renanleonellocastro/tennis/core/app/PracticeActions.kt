package io.github.renanleonellocastro.tennis.core.app

import io.github.renanleonellocastro.tennis.core.flow.Notice
import io.github.renanleonellocastro.tennis.core.practice.PracticeBlock
import io.github.renanleonellocastro.tennis.core.report.ReportValues
import io.github.renanleonellocastro.tennis.core.session.PracticeSession
import io.github.renanleonellocastro.tennis.core.share.ShareLink

/** The practice screens: hits, misses and blocks, the menu and the summary. While paused, a press resumes, with a buzz. */
class PracticeActions(private val state: AppState, private val session: PracticeSession) {
    val hits: Int get() = session.log.hits
    val misses: Int get() = session.log.misses
    val blockNumber: Int get() = session.log.blockNumber
    val isPaused: Boolean get() = session.isPaused
    val timerSeconds: Int get() = session.recorder.clock.timerSeconds()
    val heartRate: Int? get() = session.recorder.heartRate

    /** The success rate of the open block, such as 75%, or nothing before its first shot. */
    val rateText: String get() = if (hits + misses == 0) "" else ReportValues.percent(hits, hits + misses)

    fun blocks(): List<PracticeBlock> = session.blocks()

    fun hit() = unlessPaused { counted(session::hit) }

    fun miss() = unlessPaused { counted(session::miss) }

    fun nextBlock() = unlessPaused { if (session.closeBlock()) buzzed(Notice.GAME) }

    fun undo() = unlessPaused { if (session.undo()) buzzed(Notice.UNDO) }

    fun openMenu() = state.show(Screen.PracticeMenu)

    fun togglePause() = if (isPaused) resume() else pause(Screen.Practice)

    fun end() = pause(Screen.PracticeSummary)

    fun backToPractice() = resume()

    fun save() {
        val link = ShareLink.url(session.snapshot(), ShareLink.UNNAMED, state.ports.language)
        state.ports.settings.lastLink = link
        state.closeSession(Screen.Share(link), Farewell.SAVED)
    }

    fun askDiscard() = state.show(Screen.ConfirmDiscard)

    fun confirmDiscard() = state.closeSession(farewell = Farewell.DISCARDED)

    fun backToSummary() = state.show(Screen.PracticeSummary)

    private fun counted(count: () -> Unit) {
        count()
        buzzed(Notice.POINT)
    }

    private fun buzzed(notice: Notice) {
        state.ports.haptics.buzz(notice)
        state.show(Screen.Practice)
    }

    private fun pause(next: Screen) {
        session.pause()
        state.ports.exercise.pause()
        state.show(next)
    }

    private fun resume() {
        session.resume()
        state.ports.exercise.resume()
        state.show(Screen.Practice)
    }

    private fun unlessPaused(action: () -> Unit) = if (isPaused) wake() else action()

    private fun wake() {
        state.ports.haptics.buzz(Notice.GAME)
        resume()
    }
}
