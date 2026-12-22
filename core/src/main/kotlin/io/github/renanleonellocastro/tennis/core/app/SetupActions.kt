package io.github.renanleonellocastro.tennis.core.app

import io.github.renanleonellocastro.tennis.core.model.MatchFormat
import io.github.renanleonellocastro.tennis.core.model.MatchSetup
import io.github.renanleonellocastro.tennis.core.model.Player

/** The setup screen: each row moves to its next option, and Start begins the match. */
class SetupActions(private val state: AppState) {
    val setup: MatchSetup get() = state.setupDraft
    val hasGps: Boolean get() = state.ports.gps.hasGps()

    fun nextFormat() = change { it.copy(format = MatchFormat.entries[(it.format.ordinal + 1) % MatchFormat.entries.size]) }

    fun toggleAdvantage() = change { it.copy(isNoAdvantage = !it.isNoAdvantage) }

    fun toggleDetail() = change { it.copy(isDetailed = !it.isDetailed) }

    fun toggleFirstServer() = change { it.copy(firstServer = Player.opponentOf(it.firstServer)) }

    fun toggleGps() = change { it.copy(usesGps = !it.usesGps) }

    /** Remembers the setup for next time and starts the match. A stored match is replaced. A watch without GPS records none. */
    fun start() {
        state.ports.settings.setup = setup
        state.beginMatch(state.ports.sessions.newMatch(setup.copy(usesGps = setup.usesGps && hasGps)))
    }

    fun back() = state.show(Screen.Home)

    private fun change(edit: (MatchSetup) -> MatchSetup) {
        state.setupDraft = edit(state.setupDraft)
        state.show(Screen.Setup)
    }
}
