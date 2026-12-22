package io.github.renanleonellocastro.tennis.core.workout

import io.github.renanleonellocastro.tennis.core.model.MatchTags
import io.github.renanleonellocastro.tennis.core.model.Surface
import io.github.renanleonellocastro.tennis.core.practice.MotionStamp
import io.github.renanleonellocastro.tennis.core.share.ActivityRecord
import io.github.renanleonellocastro.tennis.core.share.ActivityTotals
import io.github.renanleonellocastro.tennis.core.support.FakeTime
import io.github.renanleonellocastro.tennis.core.support.MemoryStore
import io.github.renanleonellocastro.tennis.core.support.SampleMatch
import io.github.renanleonellocastro.tennis.core.session.SessionFactory
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class WorkoutFactoryTest {
    @Test
    fun `a match has its score, tags, body data and one lap per set`() {
        val time = FakeTime()
        val session = SampleMatch.play(time)
        val workout = session.workout(MatchTags(Surface.HARD))!!
        assertEquals(WorkoutKind.MATCH, workout.kind)
        assertEquals(time.epoch, workout.startEpochSeconds)
        assertEquals(SampleMatch.SCORE, workout.score)
        assertEquals(Surface.HARD, workout.tags.surface)
        assertEquals(listOf(Lap(0, workout.totals.elapsedSeconds)), workout.laps)
        assertEquals(SampleMatch.GAMES * 4, workout.heart.size)
        assertEquals(SampleMatch.GAMES * 4, workout.route.size)
    }

    @Test
    fun `a set still open is a lap of its own and a lap without length is left out`() {
        val record = ActivityRecord(10, ActivityTotals(90, 90, null, null, null), emptyList(), emptyList())
        val stamps = listOf(0, 40, 40, 90).map { MotionStamp(it, null, null) }
        val workout = WorkoutFactory.match(record, "6-4 1-0", MatchTags(), stamps)!!
        assertEquals(listOf(Lap(0, 40), Lap(40, 90)), workout.laps)
    }

    @Test
    fun `an activity without a start time has no workout`() {
        val record = ActivityRecord(null, ActivityTotals(5, 5, null, null, null), emptyList(), emptyList())
        assertNull(WorkoutFactory.match(record, "", MatchTags(), emptyList()))
        assertNull(WorkoutFactory.practice(record, emptyList()))
    }

    @Test
    fun `a practice has one lap per block`() {
        val time = FakeTime()
        val practice = SessionFactory(time, MemoryStore()).newPractice()
        practice.hit()
        time.advanceSeconds(30)
        practice.closeBlock()
        practice.miss()
        time.advanceSeconds(20)
        val workout = practice.workout()!!
        assertEquals(WorkoutKind.PRACTICE, workout.kind)
        assertEquals(listOf(Lap(0, 30), Lap(30, 50)), workout.laps)
        assertEquals("", workout.score)
    }

    @Test
    fun `kinds are found by their code`() {
        assertEquals(WorkoutKind.PRACTICE, WorkoutKind.of("practice"))
    }
}
