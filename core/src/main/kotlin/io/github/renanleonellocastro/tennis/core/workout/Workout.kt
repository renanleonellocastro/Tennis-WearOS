package io.github.renanleonellocastro.tennis.core.workout

import io.github.renanleonellocastro.tennis.core.model.MatchTags
import io.github.renanleonellocastro.tennis.core.share.ActivityTotals
import io.github.renanleonellocastro.tennis.core.share.GpsSample
import io.github.renanleonellocastro.tennis.core.share.HeartSample

/**
 * A finished match or practice as a health app stores it: when it happened,
 * what the watch measured, the route and one lap per set or block. Unlike the
 * share link, it keeps the GPS positions, so it only travels to the paired phone.
 */
data class Workout(
    val kind: WorkoutKind,
    val startEpochSeconds: Long,
    val totals: ActivityTotals,
    val score: String,
    val tags: MatchTags,
    val heart: List<HeartSample>,
    val route: List<GpsSample>,
    val laps: List<Lap>,
) {
    val endEpochSeconds: Long get() = startEpochSeconds + maxOf(totals.elapsedSeconds, 1)
}
