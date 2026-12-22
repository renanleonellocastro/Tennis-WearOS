package io.github.renanleonellocastro.tennis.core.model

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class PointEntryTest {
    @Test
    fun `packs a point as the Garmin app does`() {
        // The example of docs/DATA_FORMAT.md: my point at 20 seconds with a heart rate of 120.
        assertEquals(0x00028F01, PointEntry.point(Player.ME, Ending.NONE, 20, 120))
    }

    @Test
    fun `reads back every part of a point`() {
        val entry = PointEntry.point(Player.OPPONENT, Ending.ERROR_OUT, 3600, 175)
        assertFalse(PointEntry.isFault(entry))
        assertEquals(Player.OPPONENT, PointEntry.winner(entry))
        assertEquals(Ending.ERROR_OUT, PointEntry.ending(entry))
        assertEquals(3600, PointEntry.time(entry))
        assertEquals(175, PointEntry.heartRate(entry))
    }

    @Test
    fun `a fault has no heart rate when the watch had none`() {
        val entry = PointEntry.fault(5, null)
        assertTrue(PointEntry.isFault(entry))
        assertNull(PointEntry.heartRate(entry))
    }

    @Test
    fun `clamps the clock and the heart rate to their bits`() {
        val entry = PointEntry.point(Player.ME, Ending.WINNER, 99_999, 300)
        assertEquals(PointEntry.TIME_MAX, PointEntry.time(entry))
        assertEquals(PointEntry.HEART_RATE_MAX, PointEntry.heartRate(entry))
        assertEquals(0, PointEntry.time(PointEntry.fault(-4, -1)))
    }
}
