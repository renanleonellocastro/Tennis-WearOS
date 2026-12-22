package io.github.renanleonellocastro.tennis.core.session

import io.github.renanleonellocastro.tennis.core.share.GpsSample
import io.github.renanleonellocastro.tennis.core.share.HeartSample
import io.github.renanleonellocastro.tennis.core.support.FakeTime
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class ActivityRecorderTest {
    private val time = FakeTime()

    private fun recorder(saved: RecordedActivity = RecordedActivity(startEpochSeconds = 7)) =
        ActivityRecorder(ActivityClock(time), saved)

    @Test
    fun `keeps one heart rate and one position a second`() {
        val recorder = recorder()
        recorder.onReading(ExerciseReading(heartRate = 100, latitude = 1.0, longitude = 2.0))
        recorder.onReading(ExerciseReading(heartRate = 101, latitude = 1.5))
        time.advanceSeconds(1)
        recorder.onReading(ExerciseReading(latitude = 3.0))
        val record = recorder.record()
        assertEquals(listOf(HeartSample(0, 100)), record.heart)
        assertEquals(listOf(GpsSample(0, 1.0, 2.0), GpsSample(1, 3.0, 2.0)), record.gps)
        assertEquals(101, recorder.heartRate)
    }

    @Test
    fun `totals add the newest reading to what a resumed activity had counted`() {
        val recorder = recorder(RecordedActivity(startEpochSeconds = 7, calories = 50, steps = null, distanceMeters = 9))
        recorder.onReading(ExerciseReading(calories = 10, steps = 30))
        val totals = recorder.record().totals
        assertEquals(60, totals.calories)
        assertEquals(30, totals.steps)
        assertEquals(9, totals.distanceMeters)
        assertNull(recorder().record().totals.distanceMeters)
        assertEquals(7L, recorder.stored().startEpochSeconds)
    }

    @Test
    fun `a position without a longitude keeps zero for it`() {
        val recorder = recorder()
        recorder.onReading(ExerciseReading(latitude = 5.0))
        assertEquals(0.0, recorder.record().gps.single().longitude)
        assertEquals(0, recorder.motionStamp().activitySeconds)
    }
}
