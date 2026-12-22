package io.github.renanleonellocastro.tennis.core.engine

import io.github.renanleonellocastro.tennis.core.model.Ending
import io.github.renanleonellocastro.tennis.core.model.Player
import io.github.renanleonellocastro.tennis.core.model.PointEntry

/**
 * Applies entries to the score and counts as it goes. For each entry that ends
 * a point it notes the situation before the entry and then credits the point.
 */
class StatisticsCollector(private val statistics: MatchStatistics) {
    /** Applies the entry to the state, counts what it did and returns its Outcome flags. */
    fun record(state: MatchState, entry: Int): Int {
        val endsPoint = !PointEntry.isFault(entry) || state.isSecondServe
        val situation = PointSituation.before(state, entry)
        val outcome = state.apply(entry)
        if (endsPoint) {
            recordPoint(situation, entry, outcome)
        }
        return outcome
    }

    private fun recordPoint(situation: PointSituation, entry: Int, outcome: Int) {
        recordServe(situation, entry)
        recordEnding(situation, PointEntry.ending(entry))
        statistics.noteRun(situation.winner)
        recordBreakPoint(situation)
        PointEntry.heartRate(entry)?.takeIf { situation.wasDecidingPoint }?.let(statistics::addDecidingHeartRate)
        statistics.notePointTime(PointEntry.time(entry))
        if (Outcome.has(outcome, Outcome.GAME)) {
            recordGame(situation, PointEntry.time(entry))
        }
    }

    private fun recordServe(situation: PointSituation, entry: Int) {
        val server = situation.server
        statistics.add(Stat.POINTS_WON, situation.winner)
        statistics.add(Stat.SERVICE_POINTS, server)
        if (PointEntry.isFault(entry)) {
            statistics.add(Stat.DOUBLE_FAULTS, server)
        }
        recordServeIn(situation)
    }

    private fun recordServeIn(situation: PointSituation) {
        if (!situation.wasSecondServe) {
            statistics.add(Stat.FIRST_SERVES_IN, situation.server)
        }
        if (situation.winner == situation.server) {
            val won = if (situation.wasSecondServe) Stat.SECOND_SERVE_POINTS_WON else Stat.FIRST_SERVE_POINTS_WON
            statistics.add(won, situation.server)
        }
    }

    /** A winner or an ace belongs to the player who won the point, an error to the player who lost it. */
    private fun recordEnding(situation: PointSituation, ending: Int) {
        if (ending != Ending.NONE) {
            statistics.add(Stat.forEnding(ending), Ending.authorOf(ending, situation.winner))
        }
    }

    private fun recordBreakPoint(situation: PointSituation) {
        val holder = situation.breakPointHolder
        if (holder == Player.NONE) {
            return
        }
        statistics.add(Stat.BREAK_POINT_CHANCES, holder)
        if (situation.winner == holder) {
            statistics.add(Stat.BREAK_POINTS_WON, holder)
        }
    }

    private fun recordGame(situation: PointSituation, time: Int) {
        statistics.closeGame(time)
        if (situation.wasTieBreak) {
            return
        }
        statistics.add(Stat.SERVICE_GAMES_PLAYED, situation.server)
        if (situation.winner == situation.server) {
            statistics.add(Stat.SERVICE_GAMES_WON, situation.server)
        }
    }
}
