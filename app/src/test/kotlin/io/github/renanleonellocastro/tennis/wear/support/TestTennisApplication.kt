package io.github.renanleonellocastro.tennis.wear.support

import io.github.renanleonellocastro.tennis.wear.AppGraph
import io.github.renanleonellocastro.tennis.wear.TennisApplication

/** The app with fake Health Services, phone and clock; storage and vibration are the real Android ones. */
class TestTennisApplication : TennisApplication() {
    val exercise = FakeExercise()
    val opened = mutableListOf<String>()
    val time = ManualTime()

    override fun createGraph(): AppGraph = AppGraph(this, { exercise }, { opened += it }, time)
}
