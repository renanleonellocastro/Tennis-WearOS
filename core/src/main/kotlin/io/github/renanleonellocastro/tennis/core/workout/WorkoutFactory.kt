package io.github.renanleonellocastro.tennis.core.workout

import io.github.renanleonellocastro.tennis.core.model.MatchTags
import io.github.renanleonellocastro.tennis.core.practice.MotionStamp
import io.github.renanleonellocastro.tennis.core.practice.PracticeBlock
import io.github.renanleonellocastro.tennis.core.share.ActivityRecord

/** Builds the workout of a session; an activity without a start time has none. */
object WorkoutFactory {
    /** setEnds holds the stamps of the activity start and of the end of each set, as the session keeps them. */
    fun match(record: ActivityRecord, score: String, tags: MatchTags, setEnds: List<MotionStamp>): Workout? =
        workout(WorkoutKind.MATCH, record, score, tags, setEnds.zipWithNext { start, end -> Lap(start.activitySeconds, end.activitySeconds) })

    /** The blocks follow each other from the start of the practice. */
    fun practice(record: ActivityRecord, blocks: List<PracticeBlock>): Workout? {
        val ends = blocks.runningFold(0) { seconds, block -> seconds + block.durationSeconds }
        return workout(WorkoutKind.PRACTICE, record, "", MatchTags(), ends.zipWithNext(::Lap))
    }

    private fun workout(kind: WorkoutKind, record: ActivityRecord, score: String, tags: MatchTags, laps: List<Lap>): Workout? =
        record.startEpochSeconds?.let { start ->
            Workout(kind, start, record.totals, score, tags, record.heart, record.gps, laps.filter { it.hasLength })
        }
}
