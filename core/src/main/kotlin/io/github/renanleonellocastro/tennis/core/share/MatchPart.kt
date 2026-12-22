package io.github.renanleonellocastro.tennis.core.share

import io.github.renanleonellocastro.tennis.core.engine.LoggedEntry
import io.github.renanleonellocastro.tennis.core.practice.MotionStamp
import io.github.renanleonellocastro.tennis.core.practice.MotionSplit

/** The match part of a snapshot: the setup word, the packed entries and the movement of each set. */
object MatchPart {
    /** setEnds holds the stamps of the activity start, of each set end and of the end of the activity. */
    fun of(setupWord: Int, entries: List<LoggedEntry>, setEnds: List<MotionStamp>): Map<String, Any?> = linkedMapOf(
        "setup" to setupWord,
        "entries" to entries.map { it.word },
        "outs" to entries.map { it.outSide },
        "times" to entries.map { it.activitySeconds },
        "sets" to setEnds.zipWithNext { start, end -> listOf(MotionSplit.steps(start, end), MotionSplit.meters(start, end)) },
        "log" to listOf(entries.size, entries.size, 0),
    )
}
