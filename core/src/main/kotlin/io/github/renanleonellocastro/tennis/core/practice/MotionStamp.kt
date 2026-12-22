package io.github.renanleonellocastro.tennis.core.practice

/** The activity clock and movement totals at one moment, to split them between sets or blocks. */
data class MotionStamp(val activitySeconds: Int, val steps: Int?, val distanceMeters: Int?)
