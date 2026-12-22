package io.github.renanleonellocastro.tennis.core.session

import kotlinx.serialization.Serializable

/** What a stored activity had recorded, as plain numbers. */
@Serializable
data class StoredActivityRecord(
    val start: Long?,
    val clock: List<Long>,
    val totals: List<Int?>,
    val heart: List<List<Int>>,
    val gps: List<List<Double>>,
)
