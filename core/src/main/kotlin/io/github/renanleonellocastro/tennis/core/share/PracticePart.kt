package io.github.renanleonellocastro.tennis.core.share

import io.github.renanleonellocastro.tennis.core.practice.PracticeBlock

/** The practice part of a snapshot: one row for each block. */
object PracticePart {
    fun of(blocks: List<PracticeBlock>): Map<String, Any?> = linkedMapOf(
        "blocks" to blocks.map { listOf(it.hits, it.misses, it.durationSeconds, it.steps, it.distanceMeters) },
    )
}
