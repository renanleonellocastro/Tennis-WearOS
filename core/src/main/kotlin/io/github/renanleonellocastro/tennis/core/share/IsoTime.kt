package io.github.renanleonellocastro.tennis.core.share

import java.time.Instant
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter

/** ISO 8601 in UTC as the viewer writes the start of an activity: 2026-11-17T10:00:00+00:00. */
object IsoTime {
    private val FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'+00:00'").withZone(ZoneOffset.UTC)

    fun of(epochSeconds: Long): String = FORMAT.format(Instant.ofEpochSecond(epochSeconds))
}
