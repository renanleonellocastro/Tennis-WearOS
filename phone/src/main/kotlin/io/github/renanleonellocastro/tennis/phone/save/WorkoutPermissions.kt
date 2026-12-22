package io.github.renanleonellocastro.tennis.phone.save

import androidx.health.connect.client.permission.HealthPermission
import androidx.health.connect.client.records.DistanceRecord
import androidx.health.connect.client.records.ExerciseSessionRecord
import androidx.health.connect.client.records.HeartRateRecord
import androidx.health.connect.client.records.StepsRecord
import androidx.health.connect.client.records.TotalCaloriesBurnedRecord

/** The Health Connect permissions the app asks for: writing only, never reading. */
object WorkoutPermissions {
    val EXERCISE = HealthPermission.getWritePermission(ExerciseSessionRecord::class)
    const val ROUTE = HealthPermission.PERMISSION_WRITE_EXERCISE_ROUTE
    val HEART_RATE = HealthPermission.getWritePermission(HeartRateRecord::class)
    val CALORIES = HealthPermission.getWritePermission(TotalCaloriesBurnedRecord::class)
    val STEPS = HealthPermission.getWritePermission(StepsRecord::class)
    val DISTANCE = HealthPermission.getWritePermission(DistanceRecord::class)

    /** Everything the app may write; only the exercise itself is needed to save. */
    val ALL = setOf(EXERCISE, ROUTE, HEART_RATE, CALORIES, STEPS, DISTANCE)
}
