package io.github.renanleonellocastro.tennis.core.flow

import io.github.renanleonellocastro.tennis.core.model.Ending

/** Where the logging of a point stands in detailed mode. */
sealed interface PointStep {
    /** Waiting for the next point or fault. */
    data object Idle : PointStep

    /** The winner is known; the screen asks how the point ended. */
    data class HowItEnded(val winner: Int, val endings: List<Int>) : PointStep {
        /** The player who hit the last ball with this ending, shown under each choice. */
        fun hitterOf(ending: Int): Int = Ending.authorOf(ending, winner)
    }

    /** The point ended with a ball out; the screen asks where it went, seen by the player who hit it. */
    data class WhereOut(val winner: Int, val hitter: Int) : PointStep
}
