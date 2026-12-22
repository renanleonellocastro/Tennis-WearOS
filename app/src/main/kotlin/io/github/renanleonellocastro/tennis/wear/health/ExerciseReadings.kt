package io.github.renanleonellocastro.tennis.wear.health

import androidx.health.services.client.ExerciseUpdateCallback
import androidx.health.services.client.data.Availability
import androidx.health.services.client.data.DataPointContainer
import androidx.health.services.client.data.DataType
import androidx.health.services.client.data.ExerciseLapSummary
import androidx.health.services.client.data.ExerciseUpdate
import io.github.renanleonellocastro.tennis.core.session.ExerciseReading

/** Turns each update of Health Services into the reading the core records. */
class ExerciseReadings(private val onReading: (ExerciseReading) -> Unit) : ExerciseUpdateCallback {
    override fun onExerciseUpdateReceived(update: ExerciseUpdate) = onReading(readingOf(update.latestMetrics))

    private fun readingOf(metrics: DataPointContainer): ExerciseReading {
        val location = metrics.getData(DataType.LOCATION).lastOrNull()?.value
        return ExerciseReading(
            heartRate = metrics.getData(DataType.HEART_RATE_BPM).lastOrNull()?.value?.toInt(),
            calories = metrics.getData(DataType.CALORIES_TOTAL)?.total?.toInt(),
            steps = metrics.getData(DataType.STEPS_TOTAL)?.total?.toInt(),
            distanceMeters = metrics.getData(DataType.DISTANCE_TOTAL)?.total?.toInt(),
            latitude = location?.latitude,
            longitude = location?.longitude,
        )
    }

    override fun onLapSummaryReceived(lapSummary: ExerciseLapSummary) = Unit

    override fun onRegistered() = Unit

    override fun onRegistrationFailed(throwable: Throwable) = Unit

    override fun onAvailabilityChanged(dataType: DataType<*, *>, availability: Availability) = Unit

    companion object {
        private val BODY = setOf(DataType.HEART_RATE_BPM, DataType.CALORIES_TOTAL, DataType.STEPS_TOTAL, DataType.DISTANCE_TOTAL)

        fun dataTypes(usesGps: Boolean): Set<DataType<*, *>> = if (usesGps) BODY + DataType.LOCATION else BODY
    }
}
