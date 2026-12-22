package io.github.renanleonellocastro.tennis.wear.device

import android.os.SystemClock
import io.github.renanleonellocastro.tennis.core.session.TimeSource

/** The clocks of the watch. */
class SystemTime : TimeSource {
    override fun monotonicMillis(): Long = SystemClock.elapsedRealtime()

    override fun epochSeconds(): Long = System.currentTimeMillis() / MILLIS_PER_SECOND

    private companion object {
        const val MILLIS_PER_SECOND = 1000L
    }
}
