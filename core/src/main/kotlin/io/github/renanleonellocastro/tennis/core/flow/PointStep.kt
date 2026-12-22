package io.github.renanleonellocastro.tennis.core.flow

/** Where the logging of a point stands in detailed mode. */
sealed interface PointStep {
    /** Waiting for the next point or fault. */
    data object Idle : PointStep

    /** The winner is known; the screen asks how the point ended. */
    data class HowItEnded(val winner: Int, val endings: List<Int>) : PointStep

    /** The point ended with a ball out; the screen asks where it went, seen by the player who hit it. */
    data class WhereOut(val winner: Int, val hitter: Int) : PointStep
}
