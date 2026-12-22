package io.github.renanleonellocastro.tennis.core.engine

import io.github.renanleonellocastro.tennis.core.model.MatchConfig

/** The score and statistics of a log, and where its last two games started. */
class MatchReplay private constructor(config: MatchConfig) {
    val state = MatchState(config)
    val statistics = MatchStatistics()
    private val collector = StatisticsCollector(statistics)
    private var applied = 0
    private var currentGameStart = 0
    private var previousGameStart = 0

    /** The Outcome flags of the newest entry applied, FAULT before any. */
    var lastOutcome: Int = Outcome.FAULT
        private set

    /** Applies the next entry of the log. Entries past the end of the match are ignored. */
    fun apply(entry: LoggedEntry) {
        if (state.isFinished) {
            return
        }
        val outcome = collector.record(state, entry.word)
        lastOutcome = outcome
        applied += 1
        if (Outcome.has(outcome, Outcome.GAME)) {
            previousGameStart = currentGameStart
            currentGameStart = applied
        }
    }

    fun gameStart(logSize: Int): Int = if (currentGameStart == logSize) previousGameStart else currentGameStart

    companion object {
        fun of(config: MatchConfig, log: List<LoggedEntry>): MatchReplay = MatchReplay(config).also { replay ->
            log.forEach(replay::apply)
        }
    }
}
