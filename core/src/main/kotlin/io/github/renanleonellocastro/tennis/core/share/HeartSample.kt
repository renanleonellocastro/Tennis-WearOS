package io.github.renanleonellocastro.tennis.core.share

/** One heart rate reading, at seconds since the activity started. */
data class HeartSample(val activitySeconds: Int, val beatsPerMinute: Int)
