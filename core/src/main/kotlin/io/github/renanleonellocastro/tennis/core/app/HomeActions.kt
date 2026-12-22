package io.github.renanleonellocastro.tennis.core.app

/** The home screen: a new match, a practice, the stored match and the last report. */
class HomeActions(private val state: AppState) {
    val hasStoredMatch: Boolean get() = state.ports.matchStore.load() != null
    val lastLink: String? get() = state.ports.settings.lastLink

    fun openSetup() {
        state.setupDraft = state.ports.settings.setup
        state.show(Screen.Setup)
    }

    fun startPractice() = state.beginPractice(state.ports.sessions.newPractice())

    /** Brings the stored match back; a new activity records the rest of it. */
    fun resumeMatch() {
        state.ports.matchStore.load()?.let { state.beginMatch(state.ports.sessions.resumedMatch(it)) }
    }

    fun discardStoredMatch() {
        state.ports.matchStore.clear()
        state.show(Screen.Home)
    }

    fun openLastReport() {
        lastLink?.let { state.show(Screen.Share(it)) }
    }
}
