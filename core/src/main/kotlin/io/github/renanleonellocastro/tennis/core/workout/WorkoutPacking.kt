package io.github.renanleonellocastro.tennis.core.workout

import io.github.renanleonellocastro.tennis.core.model.MatchKind
import io.github.renanleonellocastro.tennis.core.model.MatchTags
import io.github.renanleonellocastro.tennis.core.model.Surface
import io.github.renanleonellocastro.tennis.core.share.ActivityTotals
import io.github.renanleonellocastro.tennis.core.share.ColumnDeltas
import io.github.renanleonellocastro.tennis.core.share.GpsSample
import io.github.renanleonellocastro.tennis.core.share.HeartSample

/** Maps a workout to its packed numbers and back. */
object WorkoutPacking {
    const val VERSION = 1
    private const val MICRODEGREES = 1_000_000.0
    private const val HEART_COLUMNS = 2
    private const val ROUTE_COLUMNS = 3

    fun pack(workout: Workout): PackedWorkout = PackedWorkout(
        VERSION, workout.kind.code, workout.startEpochSeconds, workout.totals.toList(), workout.score,
        listOf(workout.tags.surface.code, workout.tags.kind.code),
        ColumnDeltas.of(workout.heart.map { listOf(it.activitySeconds, it.beatsPerMinute) }, HEART_COLUMNS),
        ColumnDeltas.of(workout.route.map(::routeRow), ROUTE_COLUMNS),
        workout.laps.map { listOf(it.startSeconds, it.endSeconds) },
    )

    fun unpack(packed: PackedWorkout): Workout = Workout(
        WorkoutKind.of(packed.kind), packed.start, totalsOf(packed.totals), packed.score, tagsOf(packed.tags),
        ColumnDeltas.restore(packed.heart).map { HeartSample(it[0], it[1]) },
        ColumnDeltas.restore(packed.route).map { GpsSample(it[0], it[1] / MICRODEGREES, it[2] / MICRODEGREES) },
        packed.laps.map { Lap(it[0], it[1]) },
    )

    private fun routeRow(sample: GpsSample): List<Int> =
        listOf(sample.activitySeconds, microdegrees(sample.latitude), microdegrees(sample.longitude))

    private fun microdegrees(degrees: Double): Int = Math.round(degrees * MICRODEGREES).toInt()

    private fun totalsOf(values: List<Int?>): ActivityTotals =
        ActivityTotals(values[0] ?: 0, values[1] ?: 0, values[2], values[3], values[4])

    private fun tagsOf(codes: List<Int>): MatchTags =
        MatchTags(Surface.entries.first { it.code == codes[0] }, MatchKind.entries.first { it.code == codes[1] })
}
