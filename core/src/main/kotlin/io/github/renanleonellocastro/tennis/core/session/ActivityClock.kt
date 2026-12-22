package io.github.renanleonellocastro.tennis.core.session

/**
 * The two clocks of an activity: elapsed time since the start, and timer time,
 * which stops while the activity is paused. The match clock is the timer time.
 * A resumed activity carries on from the seconds it had when it was stored.
 */
class ActivityClock(private val time: TimeSource, startOffset: ClockOffset = ClockOffset()) {
    private val startMillis = time.monotonicMillis() - startOffset.elapsedSeconds * MILLIS
    private var pausedMillis = (startOffset.elapsedSeconds - startOffset.timerSeconds) * MILLIS
    private var pauseStart: Long? = null

    val isPaused: Boolean get() = pauseStart != null

    fun pause() {
        if (pauseStart == null) {
            pauseStart = time.monotonicMillis()
        }
    }

    fun resume() {
        pauseStart?.let { pausedMillis += time.monotonicMillis() - it }
        pauseStart = null
    }

    fun elapsedSeconds(): Int = ((time.monotonicMillis() - startMillis) / MILLIS).toInt()

    fun timerSeconds(): Int {
        val pausedNow = pauseStart?.let { time.monotonicMillis() - it } ?: 0
        return ((time.monotonicMillis() - startMillis - pausedMillis - pausedNow) / MILLIS).toInt()
    }

    fun offset(): ClockOffset = ClockOffset(elapsedSeconds().toLong(), timerSeconds().toLong())

    private companion object {
        const val MILLIS = 1000L
    }
}
