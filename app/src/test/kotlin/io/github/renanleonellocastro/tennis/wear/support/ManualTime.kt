package io.github.renanleonellocastro.tennis.wear.support

import io.github.renanleonellocastro.tennis.core.session.TimeSource

/** A clock the test moves by hand. */
class ManualTime : TimeSource {
    private var millis = 0L

    fun advanceSeconds(seconds: Int) {
        millis += seconds * 1000L
    }

    override fun monotonicMillis(): Long = millis

    override fun epochSeconds(): Long = 1_797_000_000L + millis / 1000
}
