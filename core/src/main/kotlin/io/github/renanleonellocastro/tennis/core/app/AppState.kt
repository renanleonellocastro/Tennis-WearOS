package io.github.renanleonellocastro.tennis.core.app

import io.github.renanleonellocastro.tennis.core.model.MatchSetup
import io.github.renanleonellocastro.tennis.core.model.MatchTags
import io.github.renanleonellocastro.tennis.core.session.ExerciseReading
import io.github.renanleonellocastro.tennis.core.session.MatchSession
import io.github.renanleonellocastro.tennis.core.session.PracticeSession

/** The state the actions share: the screen, the session in progress and the drafts of the setup and tags. */
class AppState(val ports: AppPorts, private val onChange: () -> Unit) {
    var screen: Screen = Screen.Home
        private set
    var activeMatch: ActiveMatch? = null
        private set
    var activePractice: ActivePractice? = null
        private set
    var setupDraft: MatchSetup = ports.settings.setup
    var tagsDraft: MatchTags = ports.settings.tags

    fun show(next: Screen) {
        screen = next
        onChange()
    }

    fun onReading(reading: ExerciseReading) {
        activeMatch?.let { it.session.recorder.onReading(reading) }
        activePractice?.let { it.session.recorder.onReading(reading) }
    }

    /** Starts recording a match and opens its screen. */
    fun beginMatch(session: MatchSession) {
        activeMatch = ActiveMatch(this, session)
        ports.exercise.start(session.setup.usesGps)
        show(Screen.Match)
    }

    fun beginPractice(session: PracticeSession) {
        activePractice = ActivePractice(this, session)
        ports.exercise.start(usesGps = false)
        show(Screen.Practice)
    }

    /** Ends the exercise and forgets the session, then shows the next screen. */
    fun closeSession(next: Screen = Screen.Home) {
        ports.exercise.end()
        ports.matchStore.clear()
        activeMatch = null
        activePractice = null
        show(next)
    }
}
