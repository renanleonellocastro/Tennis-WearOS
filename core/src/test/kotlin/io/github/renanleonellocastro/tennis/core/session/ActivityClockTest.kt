package io.github.renanleonellocastro.tennis.core.session

import io.github.renanleonellocastro.tennis.core.support.FakeTime
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class ActivityClockTest {
    @Test
    fun `the timer stops while paused and the elapsed time does not`() {
        val time = FakeTime()
        val clock = ActivityClock(time)
        time.advanceSeconds(10)
        clock.pause()
        clock.pause()
        time.advanceSeconds(5)
        assertTrue(clock.isPaused)
        assertEquals(10, clock.timerSeconds())
        clock.resume()
        clock.resume()
        time.advanceSeconds(1)
        assertFalse(clock.isPaused)
        assertEquals(16, clock.elapsedSeconds())
        assertEquals(11, clock.timerSeconds())
    }

    @Test
    fun `a resumed clock goes on from its offset`() {
        val time = FakeTime(millis = 50_000)
        val clock = ActivityClock(time, ClockOffset(elapsedSeconds = 100, timerSeconds = 90))
        time.advanceSeconds(2)
        assertEquals(ClockOffset(102, 92), clock.offset())
    }
}
