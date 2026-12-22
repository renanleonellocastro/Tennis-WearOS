package io.github.renanleonellocastro.tennis.phone.support

import io.github.renanleonellocastro.tennis.core.model.MatchKind
import io.github.renanleonellocastro.tennis.core.model.MatchTags
import io.github.renanleonellocastro.tennis.core.model.Surface
import io.github.renanleonellocastro.tennis.core.share.ActivityTotals
import io.github.renanleonellocastro.tennis.core.share.GpsSample
import io.github.renanleonellocastro.tennis.core.share.HeartSample
import io.github.renanleonellocastro.tennis.core.workout.Lap
import io.github.renanleonellocastro.tennis.core.workout.Workout
import io.github.renanleonellocastro.tennis.core.workout.WorkoutKind

/** Workouts as the watch sends them. */
object SampleWorkouts {
    const val START = 1_797_000_000L

    /** A one hour match on clay, with every reading and one lap per set. */
    val match = Workout(
        WorkoutKind.MATCH, START, ActivityTotals(3600, 3500, 410, 5200, 3100), "6-4 6-3",
        MatchTags(Surface.CLAY, MatchKind.FRIENDLY),
        listOf(HeartSample(0, 98), HeartSample(60, 131), HeartSample(3600, 120), HeartSample(70, 0)),
        listOf(GpsSample(0, -23.5505, -46.6333), GpsSample(5, -23.55051, -46.63331), GpsSample(4000, -23.5, -46.6)),
        listOf(Lap(0, 1900), Lap(1900, 3700), Lap(3700, 3800)),
    )

    /** A short practice the watch measured nothing for. */
    val practice = Workout(
        WorkoutKind.PRACTICE, START, ActivityTotals(600, 600, 0, null, 0), "", MatchTags(),
        emptyList(), emptyList(), listOf(Lap(0, 300), Lap(300, 600)),
    )
}
