package io.github.renanleonellocastro.tennis.core.share

/** What the watch measured during an activity, as the share link needs it. */
data class ActivityRecord(
    val startEpochSeconds: Long?,
    val totals: ActivityTotals,
    val heart: List<HeartSample>,
    val gps: List<GpsSample>,
)
