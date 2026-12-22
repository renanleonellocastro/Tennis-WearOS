package io.github.renanleonellocastro.tennis.core.model

/**
 * Where a ball out went, seen by the player who hit it. UNKNOWN is every other
 * entry. The codes are the ones of the share link and of the activity file.
 */
object OutSide {
    const val UNKNOWN = 0
    const val LONG = 1
    const val WIDE_LEFT = 2
    const val WIDE_RIGHT = 3
    const val OWN_SIDE = 4

    /** In the order the screen offers them: left and right on their own side of the watch. */
    val CHOICES = listOf(WIDE_LEFT, WIDE_RIGHT, LONG, OWN_SIDE)
}
