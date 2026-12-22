package io.github.renanleonellocastro.tennis.core.practice

/** The part of the activity clock and movement totals that falls between two stamps. */
object MotionSplit {
    fun seconds(start: MotionStamp, end: MotionStamp): Int = end.activitySeconds - start.activitySeconds

    fun steps(start: MotionStamp, end: MotionStamp): Int? = difference(start.steps, end.steps)

    fun meters(start: MotionStamp, end: MotionStamp): Int? = difference(start.distanceMeters, end.distanceMeters)

    private fun difference(start: Int?, end: Int?): Int? = if (end == null) null else end - (start ?: 0)
}
