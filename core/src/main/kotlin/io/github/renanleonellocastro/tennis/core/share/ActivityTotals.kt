package io.github.renanleonellocastro.tennis.core.share

/** The totals of an activity; a value the watch did not measure is null. */
data class ActivityTotals(
    val elapsedSeconds: Int,
    val timerSeconds: Int,
    val calories: Int?,
    val steps: Int?,
    val distanceMeters: Int?,
) {
    fun toList(): List<Int?> = listOf(elapsedSeconds, timerSeconds, calories, steps, distanceMeters)
}
