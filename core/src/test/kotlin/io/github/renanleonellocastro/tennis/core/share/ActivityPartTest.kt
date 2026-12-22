package io.github.renanleonellocastro.tennis.core.share

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class ActivityPartTest {
    private val totals = ActivityTotals(10, 10, null, null, null)

    private fun gps(count: Int, step: (Int) -> Pair<Double, Double>) = List(count) { index ->
        val (north, east) = step(index)
        GpsSample(index, 10.0 + north / 111_000, 20.0 + east / 111_000)
    }

    @Test
    fun `a short track says nothing about the court`() {
        assertNull(ActivityPart.courtTrack(ActivityRecord(null, totals, emptyList(), gps(9) { 0.0 to 0.0 })))
    }

    @Test
    fun `a track along one direction becomes the length of the court, starting at the near end`() {
        val track = ActivityPart.courtTrack(ActivityRecord(null, totals, emptyList(), gps(10) { (it * 2.0) to 0.0 }))!!
        assertEquals(10, track.size)
        assertTrue(track.first()[2] < 0)
        assertTrue(track.all { kotlin.math.abs(it[1]) <= 1 })
        assertEquals(listOf(0, 1, 2, 3, 4, 5, 6, 7, 8, 9), track.map { it[0] })
    }

    @Test
    fun `a track that starts at the far end is turned half way round`() {
        val track = ActivityPart.courtTrack(ActivityRecord(null, totals, emptyList(), gps(11) { (20.0 - it * 2.0) to 0.3 * (it % 2) }))!!
        assertTrue(track.first()[2] <= 0)
    }

    @Test
    fun `the heart summary is the rounded average, the max and the min`() {
        val head = ActivityPart.head(ActivityRecord(0, totals, listOf(HeartSample(0, 100), HeartSample(1, 101)), emptyList()))
        assertEquals(listOf(100, 101, 100), head["heart"])
        assertEquals("1970-01-01T00:00:00+00:00", head["start"])
    }

    @Test
    fun `helpers round half to even and pack columns of deltas`() {
        assertEquals(2, HalfEven.round(2.5))
        assertEquals(4, HalfEven.round(3.5))
        assertEquals(listOf(listOf(5, 1, -2), listOf(7, 0, 3)), ColumnDeltas.of(listOf(listOf(5, 7), listOf(6, 7), listOf(4, 10)), 2))
        assertEquals(listOf(10, 10, null, null, null), totals.toList())
    }
}
