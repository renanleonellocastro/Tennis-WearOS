package io.github.renanleonellocastro.tennis.core.session

import kotlinx.serialization.Serializable

/**
 * The stored match as plain numbers, the shape kept on the watch. Only the
 * records know the storage format; StoredMatchMapper maps them to the domain.
 */
@Serializable
data class StoredMatchRecord(
    val setup: List<Int>,
    val entries: List<List<Int>>,
    val setEnds: List<List<Int?>>,
    val activity: StoredActivityRecord,
)
