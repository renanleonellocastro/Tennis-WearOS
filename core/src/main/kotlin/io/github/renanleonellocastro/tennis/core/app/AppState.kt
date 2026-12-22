package io.github.renanleonellocastro.tennis.core.app

import io.github.renanleonellocastro.tennis.core.model.MatchSetup
import io.github.renanleonellocastro.tennis.core.model.MatchTags
import io.github.renanleonellocastro.tennis.core.session.ExerciseReading
import io.github.renanleonellocastro.tennis.core.session.MatchSession
import io.github.renanleonellocastro.tennis.core.session.PracticeSession
import io.github.renanleonellocastro.tennis.core.workout.Workout
import io.github.renanleonellocastro.tennis.core.workout.WorkoutLink

/** The state the actions share: the screen, the session in progress and the drafts of the setup and tags. */
class AppState(val ports: AppPorts, private val onChange: () -> Unit) {
    var screen: Screen = Screen.Home
        private set
    var activeMatch: ActiveMatch? = null
        private set
    var activePractice: ActivePractice? = null
        private set
    /** The goodbye of the session just closed, shown over the next screen until the screen changes again. */
    var farewell: Farewell? = null
        private set
    var setupDraft: MatchSetup = ports.settings.setup
    var tagsDraft: MatchTags = ports.settings.tags

    fun show(next: Screen, farewell: Farewell? = null) {
        screen = next
        this.farewell = farewell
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

    /** Remembers the links of a saved session, ends it and shows where to open its report. */
    fun closeWithReport(link: String, workout: Workout?) {
        ports.settings.lastLink = link
        ports.settings.lastWorkout = workout?.let(WorkoutLink::of)
        closeSession(Screen.Share(link), Farewell.SAVED)
    }

    /** Ends the exercise and forgets the session, then shows the next screen with the farewell. */
    fun closeSession(next: Screen = Screen.Home, farewell: Farewell? = null) {
        ports.exercise.end()
        ports.matchStore.clear()
        activeMatch = null
        activePractice = null
        show(next, farewell)
    }
}
