package io.github.renanleonellocastro.tennis.core.session

import io.github.renanleonellocastro.tennis.core.share.GpsSample
import io.github.renanleonellocastro.tennis.core.share.HeartSample
/** What an activity had recorded when it was stored, so a resumed activity goes on from it. */
data class RecordedActivity(
    val startEpochSeconds: Long? = null,
    val clock: ClockOffset = ClockOffset(),
    val calories: Int? = null,
    val steps: Int? = null,
    val distanceMeters: Int? = null,
    val heart: List<HeartSample> = emptyList(),
    val gps: List<GpsSample> = emptyList(),
)
