package io.github.renanleonellocastro.tennis.core.session

/** The newest value of each sensor: a reading replaces only what it reports. */
fun ExerciseReading.mergedWith(newer: ExerciseReading): ExerciseReading = ExerciseReading(
    heartRate = newer.heartRate ?: heartRate,
    calories = newer.calories ?: calories,
    steps = newer.steps ?: steps,
    distanceMeters = newer.distanceMeters ?: distanceMeters,
    latitude = newer.latitude ?: latitude,
    longitude = newer.longitude ?: longitude,
)
