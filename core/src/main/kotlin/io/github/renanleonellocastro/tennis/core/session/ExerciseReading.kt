package io.github.renanleonellocastro.tennis.core.session

/** What the exercise sensors reported; a value they did not report this time is null. */
data class ExerciseReading(
    val heartRate: Int? = null,
    val calories: Int? = null,
    val steps: Int? = null,
    val distanceMeters: Int? = null,
    val latitude: Double? = null,
    val longitude: Double? = null,
)
