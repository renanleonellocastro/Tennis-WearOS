package io.github.renanleonellocastro.tennis.core.share

/**
 * The snapshot of a report as the viewer defines it (viewer/js/report/snapshot.js
 * of the Tennis repository): the few numbers the report needs. toMap() keeps the
 * key order of that file, so the JSON text is the one the viewer would write.
 */
data class Snapshot(
    val kind: String,
    val head: Map<String, Any?>,
    val kindPart: Map<String, Any?>,
    val heartRows: List<List<Int>>,
    val trackRows: List<List<Int>>?,
) {
    fun toMap(): Map<String, Any?> = linkedMapOf<String, Any?>("v" to VERSION, "kind" to kind).apply {
        putAll(head)
        putAll(kindPart)
        put("hr", heartRows)
        put("track", trackRows)
    }

    companion object {
        const val VERSION = 1
        const val KIND_MATCH = "match"
        const val KIND_PRACTICE = "practice"

        fun of(kind: String, record: ActivityRecord, kindPart: Map<String, Any?>): Snapshot =
            Snapshot(kind, ActivityPart.head(record), kindPart, ActivityPart.heartSeries(record), ActivityPart.courtTrack(record))
    }
}
