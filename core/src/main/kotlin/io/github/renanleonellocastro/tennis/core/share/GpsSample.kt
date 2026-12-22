package io.github.renanleonellocastro.tennis.core.share

/** One GPS position in degrees, at seconds since the activity started. It never leaves the watch as is. */
data class GpsSample(val activitySeconds: Int, val latitude: Double, val longitude: Double)
