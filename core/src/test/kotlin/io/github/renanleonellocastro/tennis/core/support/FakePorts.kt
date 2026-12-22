package io.github.renanleonellocastro.tennis.core.support

import io.github.renanleonellocastro.tennis.core.app.AppPorts
import io.github.renanleonellocastro.tennis.core.app.ExercisePort
import io.github.renanleonellocastro.tennis.core.app.SettingsStore
import io.github.renanleonellocastro.tennis.core.flow.Notice
import io.github.renanleonellocastro.tennis.core.model.MatchSetup
import io.github.renanleonellocastro.tennis.core.model.MatchTags
import io.github.renanleonellocastro.tennis.core.session.SessionFactory

/** Ports that record what the app asked of the platform. */
class FakePorts(val time: FakeTime = FakeTime(), val store: MemoryStore = MemoryStore()) {
    val calls = mutableListOf<String>()
    val buzzes = mutableListOf<Notice>()
    val opened = mutableListOf<String>()
    var hasGps = true
    val settings = object : SettingsStore {
        override var setup = MatchSetup()
        override var tags = MatchTags()
        override var lastLink: String? = null
        override var lastWorkout: String? = null
    }
    private val exercise = object : ExercisePort {
        override fun start(usesGps: Boolean) { calls += "start gps=$usesGps" }
        override fun pause() { calls += "pause" }
        override fun resume() { calls += "resume" }
        override fun end() { calls += "end" }
    }

    fun ports(): AppPorts = AppPorts(exercise, { buzzes += it }, { opened += it }, settings, store, SessionFactory(time, store), "pt", { hasGps }, VERSION)

    companion object {
        const val VERSION = "1.2.3"
    }
}
