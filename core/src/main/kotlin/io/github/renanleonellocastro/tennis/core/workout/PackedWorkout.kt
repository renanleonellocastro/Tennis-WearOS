package io.github.renanleonellocastro.tennis.core.workout

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * A workout as plain numbers, the shape of the workout link. The heart rate
 * and the route are columns of deltas, and positions are in millionths of a
 * degree, so the text stays short once compressed.
 */
@Serializable
data class PackedWorkout(
    @SerialName("v") val version: Int,
    @SerialName("kind") val kind: String,
    @SerialName("start") val start: Long,
    @SerialName("totals") val totals: List<Int?>,
    @SerialName("score") val score: String,
    @SerialName("tags") val tags: List<Int>,
    @SerialName("hr") val heart: List<List<Int>>,
    @SerialName("route") val route: List<List<Int>>,
    @SerialName("laps") val laps: List<List<Int>>,
)
