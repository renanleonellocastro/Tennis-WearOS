package io.github.renanleonellocastro.tennis.core.session

import io.github.renanleonellocastro.tennis.core.practice.MotionStamp
import io.github.renanleonellocastro.tennis.core.share.ActivityRecord
import io.github.renanleonellocastro.tennis.core.share.ActivityTotals
import io.github.renanleonellocastro.tennis.core.share.GpsSample
import io.github.renanleonellocastro.tennis.core.share.HeartSample

/**
 * Keeps what the sensors report during an activity: one heart rate and one
 * position a second at most, and the newest totals on top of what a resumed
 * activity had already counted.
 */
class ActivityRecorder(val clock: ActivityClock, private val saved: RecordedActivity) {
    private val heart = saved.heart.toMutableList()
    private val gps = saved.gps.toMutableList()
    private var latest = ExerciseReading()

    val heartRate: Int? get() = latest.heartRate

    fun onReading(reading: ExerciseReading) {
        val second = clock.elapsedSeconds()
        latest = latest.mergedWith(reading)
        reading.heartRate?.takeIf { heart.lastOrNull()?.activitySeconds != second }
            ?.let { heart.add(HeartSample(second, it)) }
        reading.latitude?.takeIf { gps.lastOrNull()?.activitySeconds != second }
            ?.let { gps.add(GpsSample(second, it, latest.longitude ?: 0.0)) }
    }

    fun motionStamp(): MotionStamp = MotionStamp(clock.elapsedSeconds(), steps(), meters())

    fun record(): ActivityRecord = ActivityRecord(saved.startEpochSeconds, totals(), heart.toList(), gps.toList())

    fun stored(): RecordedActivity =
        RecordedActivity(saved.startEpochSeconds, clock.offset(), calories(), steps(), meters(), heart.toList(), gps.toList())

    private fun totals(): ActivityTotals =
        ActivityTotals(clock.elapsedSeconds(), clock.timerSeconds(), calories(), steps(), meters())

    private fun calories(): Int? = saved.calories.plusReading(latest.calories)

    private fun steps(): Int? = saved.steps.plusReading(latest.steps)

    private fun meters(): Int? = saved.distanceMeters.plusReading(latest.distanceMeters)

    private fun Int?.plusReading(reading: Int?): Int? = if (this == null && reading == null) null else (this ?: 0) + (reading ?: 0)
}
