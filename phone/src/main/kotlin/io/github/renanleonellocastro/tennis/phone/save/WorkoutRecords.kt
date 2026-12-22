package io.github.renanleonellocastro.tennis.phone.save

import androidx.health.connect.client.records.DistanceRecord
import androidx.health.connect.client.records.ExerciseLap
import androidx.health.connect.client.records.ExerciseRoute
import androidx.health.connect.client.records.ExerciseSessionRecord
import androidx.health.connect.client.records.HeartRateRecord
import androidx.health.connect.client.records.Record
import androidx.health.connect.client.records.StepsRecord
import androidx.health.connect.client.records.TotalCaloriesBurnedRecord
import androidx.health.connect.client.records.metadata.Device
import androidx.health.connect.client.records.metadata.Metadata
import androidx.health.connect.client.units.Energy
import androidx.health.connect.client.units.Length
import io.github.renanleonellocastro.tennis.core.workout.Lap
import io.github.renanleonellocastro.tennis.core.workout.Workout
import java.time.Instant
import java.time.ZoneId

/**
 * The Health Connect records of a workout, as far as the user allowed them:
 * a tennis exercise with one lap per set or block and the route, plus heart
 * rate, calories, steps and distance. Each record has a fixed client id, so
 * saving the same workout again replaces it instead of adding a copy.
 */
class WorkoutRecords(private val workout: Workout, private val texts: WorkoutTexts, zone: ZoneId) {
    private val start = Instant.ofEpochSecond(workout.startEpochSeconds)
    private val end = Instant.ofEpochSecond(workout.endEpochSeconds)
    private val offset = zone.rules.getOffset(start)

    fun allowedBy(granted: Set<String>): List<Record> {
        val parts = mapOf(
            WorkoutPermissions.HEART_RATE to ::heartRate, WorkoutPermissions.CALORIES to ::calories,
            WorkoutPermissions.STEPS to ::steps, WorkoutPermissions.DISTANCE to ::distance,
        )
        return listOf(session(WorkoutPermissions.ROUTE in granted)) + parts.filterKeys { it in granted }.values.mapNotNull { it() }
    }

    private fun session(withRoute: Boolean) = ExerciseSessionRecord(
        startTime = start, startZoneOffset = offset, endTime = end, endZoneOffset = offset,
        metadata = metadata("session"), exerciseType = ExerciseSessionRecord.EXERCISE_TYPE_TENNIS,
        title = texts.title(workout), notes = texts.notes(workout), laps = laps(),
        exerciseRoute = if (withRoute) route() else null,
    )

    private fun laps(): List<ExerciseLap> = workout.laps.map(::clamped).filter { it.hasLength }
        .map { ExerciseLap(startTime = at(it.startSeconds), endTime = at(it.endSeconds)) }

    private fun clamped(lap: Lap): Lap = Lap(lap.startSeconds, minOf(lap.endSeconds, (workout.endEpochSeconds - workout.startEpochSeconds).toInt()))

    private fun route(): ExerciseRoute? = workout.route.filter { isWithin(it.activitySeconds) }
        .map { ExerciseRoute.Location(time = at(it.activitySeconds), latitude = it.latitude, longitude = it.longitude) }
        .ifEmpty { null }?.let(::ExerciseRoute)

    private fun heartRate(): Record? = workout.heart.filter { isWithin(it.activitySeconds) && it.beatsPerMinute in MIN_BEATS..MAX_BEATS }
        .map { HeartRateRecord.Sample(time = at(it.activitySeconds), beatsPerMinute = it.beatsPerMinute.toLong()) }
        .ifEmpty { null }
        ?.let { HeartRateRecord(start, offset, end, offset, samples = it, metadata = metadata("heart")) }

    private fun calories(): Record? = positive(workout.totals.calories)?.let {
        TotalCaloriesBurnedRecord(start, offset, end, offset, energy = Energy.kilocalories(it.toDouble()), metadata = metadata("calories"))
    }

    private fun steps(): Record? = positive(workout.totals.steps)?.let {
        StepsRecord(start, offset, end, offset, count = it.toLong(), metadata = metadata("steps"))
    }

    private fun distance(): Record? = positive(workout.totals.distanceMeters)?.let {
        DistanceRecord(start, offset, end, offset, distance = Length.meters(it.toDouble()), metadata = metadata("distance"))
    }

    private fun positive(total: Int?): Int? = total?.takeIf { it > 0 }

    private fun metadata(part: String): Metadata =
        Metadata.activelyRecorded(Device(type = Device.TYPE_WATCH), "tennis-${workout.startEpochSeconds}-$part", RECORD_VERSION)

    private fun at(seconds: Int): Instant = start.plusSeconds(seconds.toLong())

    /** Health Connect keeps the samples of a record inside its time. */
    private fun isWithin(seconds: Int): Boolean = seconds >= 0 && at(seconds).isBefore(end)

    private companion object {
        const val RECORD_VERSION = 1L
        const val MIN_BEATS = 1
        const val MAX_BEATS = 300
    }
}
