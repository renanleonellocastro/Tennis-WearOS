package io.github.renanleonellocastro.tennis.core.share

/** The parts of a snapshot every activity has: its start, totals, heart rate and court track. */
object ActivityPart {
    /** Fewer positions than this say nothing about where the player stood. */
    const val MIN_TRACK_POINTS = 10
    private const val DECIMETERS = 10

    fun head(record: ActivityRecord): Map<String, Any?> = linkedMapOf(
        "start" to record.startEpochSeconds?.let(IsoTime::of),
        "totals" to record.totals.toList(),
        "heart" to heartSummary(record.heart),
    )

    fun heartSeries(record: ActivityRecord): List<List<Int>> =
        record.heart.map { listOf(it.activitySeconds, it.beatsPerMinute) }

    /** Positions in decimeters relative to the court, never GPS coordinates; null without enough of them. */
    fun courtTrack(record: ActivityRecord): List<List<Int>>? {
        if (record.gps.size < MIN_TRACK_POINTS) {
            return null
        }
        return CourtFit.fit(record.gps).mapIndexed { index, point ->
            listOf(record.gps[index].activitySeconds, decimeters(point.across), decimeters(point.along))
        }
    }

    /** Average, max and min, or null with no reading. */
    private fun heartSummary(samples: List<HeartSample>): List<Int>? {
        if (samples.isEmpty()) {
            return null
        }
        val rates = samples.map { it.beatsPerMinute }
        return listOf(HalfEven.round(rates.average()), rates.max(), rates.min())
    }

    /** Whole decimeters; a tiny negative value rounds to 0, never to -0. */
    private fun decimeters(meters: Double): Int = Math.round(meters * DECIMETERS).toInt()
}
