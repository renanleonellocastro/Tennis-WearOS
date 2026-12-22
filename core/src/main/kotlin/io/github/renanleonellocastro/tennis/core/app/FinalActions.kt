package io.github.renanleonellocastro.tennis.core.app

import io.github.renanleonellocastro.tennis.core.flow.ScoreText
import io.github.renanleonellocastro.tennis.core.model.MatchKind
import io.github.renanleonellocastro.tennis.core.model.MatchTags
import io.github.renanleonellocastro.tennis.core.model.Surface
import io.github.renanleonellocastro.tennis.core.report.MatchReport
import io.github.renanleonellocastro.tennis.core.report.ReportPage
import io.github.renanleonellocastro.tennis.core.session.MatchSession
import io.github.renanleonellocastro.tennis.core.share.ShareLink

/** The final score: save with tags, read the report, discard, or go back to the match. */
class FinalActions(private val state: AppState, private val session: MatchSession, private val match: MatchActions) {
    val tags: MatchTags get() = state.tagsDraft
    val timerSeconds: Int get() = session.recorder.clock.timerSeconds()
    val winner: Int get() = session.engine.state.winner
    val score: String get() = ScoreText.of(session.engine.state)

    fun pages(): List<ReportPage> =
        MatchReport(session.engine.state, session.engine.statistics, session.recorder.record(), session.setup.isDetailed).pages()

    fun save() {
        state.tagsDraft = state.ports.settings.tags
        state.show(Screen.Tags)
    }

    fun nextSurface() = changeTags { it.copy(surface = Surface.entries[(it.surface.ordinal + 1) % Surface.entries.size]) }

    fun nextKind() = changeTags { it.copy(kind = MatchKind.entries[(it.kind.ordinal + 1) % MatchKind.entries.size]) }

    /** Remembers the tags, makes the share link of the report and ends the activity. */
    fun confirmSave() {
        state.ports.settings.tags = tags
        val link = ShareLink.url(session.snapshot(tags), ShareLink.UNNAMED, state.ports.language)
        state.ports.settings.lastLink = link
        state.closeSession(Screen.Share(link), Farewell.SAVED)
    }

    fun openReport() = state.show(Screen.Report(0))

    /** Turns the report pages; past the last page it comes back to the first. */
    fun turnPage(current: Int, step: Int) {
        val count = pages().size
        state.show(Screen.Report((current + step + count) % count))
    }

    fun askDiscard() = state.show(Screen.ConfirmDiscard)

    fun confirmDiscard() = state.closeSession(farewell = Farewell.DISCARDED)

    fun backToFinal() = state.show(Screen.Final)

    /** Back to the match; when the match was decided, its last point is taken back. */
    fun backToMatch() {
        if (session.engine.state.isFinished) {
            session.undo()
        }
        match.resume()
    }

    private fun changeTags(edit: (MatchTags) -> MatchTags) {
        state.tagsDraft = edit(state.tagsDraft)
        state.show(Screen.Tags)
    }
}
