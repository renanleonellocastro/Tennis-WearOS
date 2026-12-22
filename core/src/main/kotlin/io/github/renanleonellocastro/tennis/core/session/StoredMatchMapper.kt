package io.github.renanleonellocastro.tennis.core.session

import io.github.renanleonellocastro.tennis.core.engine.LoggedEntry
import io.github.renanleonellocastro.tennis.core.model.MatchFormat
import io.github.renanleonellocastro.tennis.core.model.MatchSetup
import io.github.renanleonellocastro.tennis.core.practice.MotionStamp
import io.github.renanleonellocastro.tennis.core.share.GpsSample
import io.github.renanleonellocastro.tennis.core.share.HeartSample

/** Maps the stored match to its plain record and back. */
object StoredMatchMapper {
    fun toRecord(match: StoredMatch): StoredMatchRecord = StoredMatchRecord(
        setup = setupNumbers(match.setup),
        entries = match.entries.map { listOf(it.word, it.outSide, it.activitySeconds) },
        setEnds = match.setEnds.map { listOf(it.activitySeconds, it.steps, it.distanceMeters) },
        activity = activityRecord(match.activity),
    )

    fun fromRecord(record: StoredMatchRecord): StoredMatch = StoredMatch(
        setup = setupOf(record.setup),
        entries = record.entries.map { LoggedEntry(it[0], it[1], it[2]) },
        setEnds = record.setEnds.map { MotionStamp(requireNotNull(it[0]), it[1], it[2]) },
        activity = activityOf(record.activity),
    )

    private fun activityRecord(activity: RecordedActivity): StoredActivityRecord = StoredActivityRecord(
        start = activity.startEpochSeconds,
        clock = listOf(activity.clock.elapsedSeconds, activity.clock.timerSeconds),
        totals = listOf(activity.calories, activity.steps, activity.distanceMeters),
        heart = activity.heart.map { listOf(it.activitySeconds, it.beatsPerMinute) },
        gps = activity.gps.map { listOf(it.activitySeconds.toDouble(), it.latitude, it.longitude) },
    )

    private fun activityOf(record: StoredActivityRecord): RecordedActivity = RecordedActivity(
        startEpochSeconds = record.start,
        clock = ClockOffset(record.clock[0], record.clock[1]),
        calories = record.totals[0],
        steps = record.totals[1],
        distanceMeters = record.totals[2],
        heart = record.heart.map { HeartSample(it[0], it[1]) },
        gps = record.gps.map { GpsSample(it[0].toInt(), it[1], it[2]) },
    )

    private fun setupNumbers(setup: MatchSetup): List<Int> =
        listOf(setup.format.code, flag(setup.isNoAdvantage), flag(setup.isDetailed), setup.firstServer, flag(setup.usesGps))

    private fun setupOf(numbers: List<Int>): MatchSetup = MatchSetup(
        format = MatchFormat.entries[numbers[0]],
        isNoAdvantage = numbers[1] == 1,
        isDetailed = numbers[2] == 1,
        firstServer = numbers[3],
        usesGps = numbers[4] == 1,
    )

    private fun flag(isSet: Boolean): Int = if (isSet) 1 else 0
}
