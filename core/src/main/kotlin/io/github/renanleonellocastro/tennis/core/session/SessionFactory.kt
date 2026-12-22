package io.github.renanleonellocastro.tennis.core.session

import io.github.renanleonellocastro.tennis.core.model.MatchSetup

/** Starts new sessions and brings a stored match back, on the clocks of the watch. */
class SessionFactory(private val time: TimeSource, private val store: MatchStore) {
    fun newMatch(setup: MatchSetup): MatchSession {
        val recorder = newRecorder()
        return MatchSession(setup, recorder, store, emptyList(), listOf(recorder.motionStamp())).also { it.save() }
    }

    fun resumedMatch(stored: StoredMatch): MatchSession {
        val recorder = ActivityRecorder(ActivityClock(time, stored.activity.clock), stored.activity)
        return MatchSession(stored.setup, recorder, store, stored.entries, stored.setEnds)
    }

    fun newPractice(): PracticeSession = PracticeSession(newRecorder())

    private fun newRecorder(): ActivityRecorder =
        ActivityRecorder(ActivityClock(time), RecordedActivity(startEpochSeconds = time.epochSeconds()))
}
