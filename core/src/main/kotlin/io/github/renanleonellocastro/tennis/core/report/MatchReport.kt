package io.github.renanleonellocastro.tennis.core.report

import io.github.renanleonellocastro.tennis.core.engine.MatchState
import io.github.renanleonellocastro.tennis.core.engine.MatchStatistics
import io.github.renanleonellocastro.tennis.core.engine.Stat
import io.github.renanleonellocastro.tennis.core.flow.ClockText
import io.github.renanleonellocastro.tennis.core.model.Player
import io.github.renanleonellocastro.tennis.core.share.ActivityRecord

/** The pages of the report on the watch. The points page needs the detailed level. */
class MatchReport(
    private val state: MatchState,
    private val statistics: MatchStatistics,
    private val record: ActivityRecord,
    private val isDetailed: Boolean,
) {
    fun pages(): List<ReportPage> = listOfNotNull(
        ReportPage(ReportTitle.SCORE, scoreRows()),
        ReportPage(ReportTitle.SERVE, serveRows()),
        ReportPage(ReportTitle.POINTS, pointRows()).takeIf { isDetailed },
        ReportPage(ReportTitle.PRESSURE, pressureRows()),
        ReportPage(ReportTitle.TIME, timeRows()),
        ReportPage(ReportTitle.BODY, bodyRows()),
    )

    private fun scoreRows(): List<ReportRow> = state.finishedSets.mapIndexed { index, set ->
        ReportRow(ReportLabel.SET, set.games[Player.ME].toString(), set.games[Player.OPPONENT].toString(), index + 1)
    } + both(ReportLabel.POINTS_WON) { count(Stat.POINTS_WON, it) }

    private fun serveRows(): List<ReportRow> = listOf(
        both(ReportLabel.FIRST_IN) { "${statistics.firstServePercent(it)}%" },
        both(ReportLabel.FIRST_WON) { ReportValues.percent(stat(Stat.FIRST_SERVE_POINTS_WON, it), stat(Stat.FIRST_SERVES_IN, it)) },
        both(ReportLabel.SECOND_WON) { ReportValues.percent(stat(Stat.SECOND_SERVE_POINTS_WON, it), statistics.secondServePoints(it)) },
        both(ReportLabel.DOUBLE_FAULTS) { count(Stat.DOUBLE_FAULTS, it) },
    )

    private fun pointRows(): List<ReportRow> = listOf(
        both(ReportLabel.ACES) { count(Stat.ACES, it) },
        both(ReportLabel.WINNERS) { count(Stat.WINNERS, it) },
        both(ReportLabel.NET_ERRORS) { count(Stat.ERRORS_NET, it) },
        both(ReportLabel.OUT_ERRORS) { count(Stat.ERRORS_OUT, it) },
    )

    private fun pressureRows(): List<ReportRow> = listOf(
        both(ReportLabel.BREAKS) { ReportValues.ratio(stat(Stat.BREAK_POINTS_WON, it), stat(Stat.BREAK_POINT_CHANCES, it)) },
        both(ReportLabel.SAVED) { ReportValues.ratio(statistics.breakPointsSaved(it), stat(Stat.BREAK_POINT_CHANCES, Player.opponentOf(it))) },
        both(ReportLabel.HOLDS) { ReportValues.ratio(stat(Stat.SERVICE_GAMES_WON, it), stat(Stat.SERVICE_GAMES_PLAYED, it)) },
        both(ReportLabel.BEST_RUN) { count(Stat.LONGEST_RUN, it) },
    )

    private fun timeRows(): List<ReportRow> {
        val times = statistics.times
        return listOf(
            ReportRow(ReportLabel.MATCH_TIME, ClockText.of(record.totals.timerSeconds)),
            ReportRow(ReportLabel.AVERAGE_GAME, ClockText.of(times.averageGameSeconds())),
            ReportRow(ReportLabel.LONGEST_GAME, ClockText.of(times.longestGameSeconds)),
            ReportRow(ReportLabel.PER_POINT, ReportValues.seconds(times.averageSecondsBetweenPoints())),
        )
    }

    private fun bodyRows(): List<ReportRow> {
        val rates = record.heart.map { it.beatsPerMinute }
        return listOf(
            ReportRow(ReportLabel.AVERAGE_HEART_RATE, ReportValues.count(rates.takeIf { it.isNotEmpty() }?.average()?.toInt())),
            ReportRow(ReportLabel.MAX_HEART_RATE, ReportValues.count(rates.maxOrNull())),
            ReportRow(ReportLabel.KEY_POINTS_HEART_RATE, ReportValues.count(statistics.times.averageDecidingHeartRate())),
            ReportRow(ReportLabel.CALORIES, ReportValues.count(record.totals.calories)),
        )
    }

    private fun stat(stat: Stat, player: Int): Int = statistics.count(stat, player)

    private fun count(stat: Stat, player: Int): String = stat(stat, player).toString()

    private fun both(label: ReportLabel, value: (Int) -> String): ReportRow =
        ReportRow(label, value(Player.ME), value(Player.OPPONENT))
}
