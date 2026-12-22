package io.github.renanleonellocastro.tennis.phone.save

import android.content.res.Resources
import io.github.renanleonellocastro.tennis.core.model.MatchKind
import io.github.renanleonellocastro.tennis.core.model.Surface
import io.github.renanleonellocastro.tennis.core.workout.Workout
import io.github.renanleonellocastro.tennis.core.workout.WorkoutKind
import io.github.renanleonellocastro.tennis.phone.R

/** The title and notes of the exercise, in the language of the phone. */
class WorkoutTexts(private val resources: Resources) {
    private val surfaces = mapOf(Surface.CLAY to R.string.surface_clay, Surface.HARD to R.string.surface_hard, Surface.GRASS to R.string.surface_grass)
    private val kinds = mapOf(MatchKind.MATCH to R.string.kind_match, MatchKind.FRIENDLY to R.string.kind_friendly)

    fun title(workout: Workout): String = when (workout.kind) {
        WorkoutKind.MATCH -> resources.getString(R.string.title_match, workout.score)
        WorkoutKind.PRACTICE -> resources.getString(R.string.title_practice)
    }

    /** The surface and the kind of match, when they were chosen; null without them. */
    fun notes(workout: Workout): String? {
        val tags = listOfNotNull(surfaces[workout.tags.surface], kinds[workout.tags.kind]).map(resources::getString)
        return tags.joinToString(", ").ifEmpty { null }
    }
}
