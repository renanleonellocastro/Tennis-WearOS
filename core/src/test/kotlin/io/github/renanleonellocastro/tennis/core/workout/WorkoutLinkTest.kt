package io.github.renanleonellocastro.tennis.core.workout

import io.github.renanleonellocastro.tennis.core.model.MatchKind
import io.github.renanleonellocastro.tennis.core.model.MatchTags
import io.github.renanleonellocastro.tennis.core.model.Surface
import io.github.renanleonellocastro.tennis.core.share.ActivityTotals
import io.github.renanleonellocastro.tennis.core.share.GpsSample
import io.github.renanleonellocastro.tennis.core.share.HeartSample
import io.github.renanleonellocastro.tennis.core.share.RawDeflate
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class WorkoutLinkTest {
    private val workout = Workout(
        WorkoutKind.MATCH, 1_797_000_000, ActivityTotals(3600, 3500, 410, 5200, 3100), "6-4 7-6(7-5)",
        MatchTags(Surface.CLAY, MatchKind.FRIENDLY),
        listOf(HeartSample(0, 98), HeartSample(1, 101), HeartSample(3, 99)),
        listOf(GpsSample(0, -23.550512, -46.633301), GpsSample(1, -23.550498, -46.633287)),
        listOf(Lap(0, 1900), Lap(1900, 3600)),
    )

    @Test
    fun `a workout travels through its link`() {
        val link = WorkoutLink.of(workout)
        assertTrue(link.startsWith("tenniswear://workout#w="))
        assertEquals(workout, WorkoutLink.parse(link))
    }

    @Test
    fun `a position keeps six decimals of a degree`() {
        val moved = workout.copy(route = listOf(GpsSample(0, 51.4999994, -0.1234567)))
        assertEquals(listOf(GpsSample(0, 51.499999, -0.123457)), WorkoutLink.parse(WorkoutLink.of(moved))!!.route)
    }

    @Test
    fun `a link without a workout gives none`() {
        assertNull(WorkoutLink.parse(null))
        assertNull(WorkoutLink.parse("https://example.org/#w=abc"))
        assertNull(WorkoutLink.parse(WorkoutLink.PREFIX + "not packed"))
        assertNull(WorkoutLink.parse(WorkoutLink.PREFIX + RawDeflate.pack("{\"v\":1}")))
    }

    @Test
    fun `totals the watch did not keep read as zero time`() {
        val packed = WorkoutPacking.pack(workout).copy(totals = listOf(null, null, null, null, null))
        assertEquals(ActivityTotals(0, 0, null, null, null), WorkoutPacking.unpack(packed).totals)
    }

    @Test
    fun `a workout lasts at least a second`() {
        val instant = workout.copy(totals = ActivityTotals(0, 0, null, null, null))
        assertEquals(workout.startEpochSeconds + 1, instant.endEpochSeconds)
        assertEquals(workout.startEpochSeconds + 3600, workout.endEpochSeconds)
    }
}
