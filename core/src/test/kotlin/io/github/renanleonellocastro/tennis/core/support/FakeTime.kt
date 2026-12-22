package io.github.renanleonellocastro.tennis.core.support

import io.github.renanleonellocastro.tennis.core.session.TimeSource

/** A clock the test moves by hand. */
class FakeTime(var millis: Long = 0, var epoch: Long = 1_797_000_000) : TimeSource {
    override fun monotonicMillis(): Long = millis

    override fun epochSeconds(): Long = epoch

    fun advanceSeconds(seconds: Int) {
        millis += seconds * 1000L
    }
}
