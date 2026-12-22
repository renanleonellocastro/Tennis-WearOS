package io.github.renanleonellocastro.tennis.core.practice

/** A block of a practice: its counts, and its time, steps and meters when the watch measured them. */
data class PracticeBlock(
    val hits: Int,
    val misses: Int,
    val durationSeconds: Int,
    val steps: Int?,
    val distanceMeters: Int?,
) {
    val shots: Int get() = hits + misses

    /** Rounded to a whole percent; null for a block with no shot. */
    val successPercent: Int? get() = if (shots == 0) null else (hits * PERCENT + shots / 2) / shots

    private companion object {
        const val PERCENT = 100
    }
}
