package io.github.renanleonellocastro.tennis.core.app

/** The home screen: a new match, a practice, the stored match, the last report and the about screen. */
class HomeActions(private val state: AppState) {
    val hasStoredMatch: Boolean get() = state.ports.matchStore.load() != null
    val lastLink: String? get() = state.ports.settings.lastLink
    val version: String get() = state.ports.version

    fun openSetup() {
        state.setupDraft = state.ports.settings.setup
        state.show(Screen.Setup)
    }

    fun startPractice() = state.beginPractice(state.ports.sessions.newPractice())

    /** Brings the stored match back; a new activity records the rest of it. */
    fun resumeMatch() {
        state.ports.matchStore.load()?.let { state.beginMatch(state.ports.sessions.resumedMatch(it)) }
    }

    fun askDiscardStoredMatch() = state.show(Screen.ConfirmDiscardStored)

    fun confirmDiscardStoredMatch() {
        state.ports.matchStore.clear()
        state.show(Screen.Home, Farewell.DISCARDED)
    }

    fun openLastReport() {
        lastLink?.let { state.show(Screen.Share(it)) }
    }

    fun openAbout() = state.show(Screen.About)

    fun backHome() = state.show(Screen.Home)
}
