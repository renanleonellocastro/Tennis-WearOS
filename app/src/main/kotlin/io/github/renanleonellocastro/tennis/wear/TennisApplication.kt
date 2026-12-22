package io.github.renanleonellocastro.tennis.wear

import android.app.Application

/** Holds the app graph for the whole process, so a match outlives its screens. */
open class TennisApplication : Application() {
    val graph: AppGraph by lazy { createGraph() }

    /** The real watch: Health Services, storage, vibration and the paired phone. Tests replace it. */
    protected open fun createGraph(): AppGraph = AppGraph.forWatch(this)
}
