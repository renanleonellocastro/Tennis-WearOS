package io.github.renanleonellocastro.tennis.core.session

/** The clocks of the watch, passed in so the sessions stay testable. */
interface TimeSource {
    /** A clock that never jumps, in milliseconds, for durations. */
    fun monotonicMillis(): Long

    /** The wall clock in seconds since 1970, for the start of an activity. */
    fun epochSeconds(): Long
}
