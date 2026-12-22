package io.github.renanleonellocastro.tennis.core.workout

import io.github.renanleonellocastro.tennis.core.share.RawDeflate
import kotlinx.serialization.json.Json

/**
 * The link the watch opens on the paired phone to save a workout in Health
 * Connect: the packed workout as JSON, compressed like the share link, after
 * the # of a tenniswear:// link that only the Tennis phone app answers.
 */
object WorkoutLink {
    const val PREFIX = "tenniswear://workout#w="
    private val json = Json { ignoreUnknownKeys = true }

    fun of(workout: Workout): String =
        PREFIX + RawDeflate.pack(json.encodeToString(PackedWorkout.serializer(), WorkoutPacking.pack(workout)))

    /** The workout of a link, or null when the link holds none. */
    fun parse(link: String?): Workout? {
        if (link == null || !link.startsWith(PREFIX)) {
            return null
        }
        return runCatching { decoded(link.removePrefix(PREFIX)) }.getOrNull()
    }

    private fun decoded(packed: String): Workout =
        WorkoutPacking.unpack(json.decodeFromString(PackedWorkout.serializer(), RawDeflate.unpack(packed)))
}
