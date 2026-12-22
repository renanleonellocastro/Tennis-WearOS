package io.github.renanleonellocastro.tennis.core.session

/** The seconds an activity clock had already counted, so a resumed activity goes on from them. */
data class ClockOffset(val elapsedSeconds: Long = 0, val timerSeconds: Long = 0)
