package io.github.renanleonellocastro.tennis.core.engine

/** When an entry was marked: the match clock, the activity clock and the heart rate, if the watch had one. */
data class EntryStamp(val matchSeconds: Int, val activitySeconds: Int, val heartRate: Int?)
