package io.github.renanleonellocastro.tennis.core.engine

import io.github.renanleonellocastro.tennis.core.model.Ending
import io.github.renanleonellocastro.tennis.core.model.MatchConfig
import io.github.renanleonellocastro.tennis.core.model.OutSide
import io.github.renanleonellocastro.tennis.core.model.PointEntry

/**
 * The scoring engine: it appends entries to the point log, removes the last
 * ones on undo and keeps the score and the statistics the log adds up to. The
 * log is the single source of truth: after any correction everything is
 * replayed from it, which a watch of today does in no time.
 */
class MatchEngine(val config: MatchConfig, entries: List<LoggedEntry> = emptyList()) {
    private val log = entries.toMutableList()
    private var replay = MatchReplay.of(config, log)

    val state: MatchState get() = replay.state
    val statistics: MatchStatistics get() = replay.statistics
    val entries: List<LoggedEntry> get() = log.toList()

    /** What the newest entry did, as Outcome flags. */
    val lastOutcome: Int get() = replay.lastOutcome

    /** Logs a missed serve; the second in a row is a double fault. False when the match is over. */
    fun fault(stamp: EntryStamp): Boolean =
        record(LoggedEntry(PointEntry.fault(stamp.matchSeconds, stamp.heartRate), activitySeconds = stamp.activitySeconds))

    /** Logs a played point. False when the match is over or an ace is claimed for the receiver. */
    fun point(winner: Int, ending: Int, stamp: EntryStamp, outSide: Int = OutSide.UNKNOWN): Boolean {
        if (ending == Ending.ACE && winner != state.server) {
            return false
        }
        val word = PointEntry.point(winner, ending, stamp.matchSeconds, stamp.heartRate)
        return record(LoggedEntry(word, outSide, stamp.activitySeconds))
    }

    private fun record(entry: LoggedEntry): Boolean {
        if (state.isFinished) {
            return false
        }
        log.add(entry)
        replay.apply(entry)
        return true
    }

    /** Removes the last entry. False when the log is empty. */
    fun undo(): Boolean = truncate(log.size - 1)

    /** Cuts the log back to its first size entries. False when that would remove nothing. */
    fun truncate(size: Int): Boolean {
        if (size < 0 || size >= log.size) {
            return false
        }
        log.subList(size, log.size).clear()
        replay = MatchReplay.of(config, log)
        return true
    }

    /** Where the game in progress starts in the log, or the game before it when it has no entry yet. */
    fun gameStart(): Int = replay.gameStart(log.size)
}
