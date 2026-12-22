package io.github.renanleonellocastro.tennis.core.workout

/** One set of a match or one block of a practice, in seconds since the activity started. */
data class Lap(val startSeconds: Int, val endSeconds: Int) {
    val hasLength: Boolean get() = endSeconds > startSeconds
}
