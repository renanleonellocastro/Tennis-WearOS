package io.github.renanleonellocastro.tennis.wear.support

import io.github.renanleonellocastro.tennis.core.app.ExercisePort

/** Records what the app asked of Health Services. */
class FakeExercise : ExercisePort {
    val calls = mutableListOf<String>()

    override fun start(usesGps: Boolean) {
        calls += "start gps=$usesGps"
    }

    override fun pause() {
        calls += "pause"
    }

    override fun resume() {
        calls += "resume"
    }

    override fun end() {
        calls += "end"
    }
}
