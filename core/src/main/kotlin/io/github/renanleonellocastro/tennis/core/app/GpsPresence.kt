package io.github.renanleonellocastro.tennis.core.app

/** Whether the watch has a GPS; a watch without one has no GPS row in the setup. */
fun interface GpsPresence {
    fun hasGps(): Boolean
}
