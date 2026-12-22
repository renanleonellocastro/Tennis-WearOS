package io.github.renanleonellocastro.tennis.core.engine

import io.github.renanleonellocastro.tennis.core.model.Player

/** The numbers of a match for both players. StatisticsCollector fills them in; the report only reads them. */
class MatchStatistics {
    private val counts = Array(Stat.entries.size) { IntArray(Player.COUNT) }
    private val clock = PointClock()
    private var runPlayer = Player.NONE
    private var runLength = 0

    fun add(stat: Stat, player: Int) {
        counts[stat.ordinal][player] += 1
    }

    fun count(stat: Stat, player: Int): Int = counts[stat.ordinal][player]

    /** A point for the winner: the run of points in a row and its record. */
    fun noteRun(winner: Int) {
        runLength = if (winner == runPlayer) runLength + 1 else 1
        runPlayer = winner
        val longest = counts[Stat.LONGEST_RUN.ordinal]
        longest[winner] = maxOf(longest[winner], runLength)
    }

    fun notePointTime(time: Int) = clock.notePoint(time)

    fun closeGame(time: Int) = clock.closeGame(time)

    fun addDecidingHeartRate(heartRate: Int) = clock.addDecidingHeartRate(heartRate)

    val times: PointClock get() = clock

    /** Rounded to a whole percent; zero before the player has served. */
    fun firstServePercent(player: Int): Int {
        val served = count(Stat.SERVICE_POINTS, player)
        return if (served == 0) 0 else (count(Stat.FIRST_SERVES_IN, player) * PERCENT + served / 2) / served
    }

    fun secondServePoints(player: Int): Int = count(Stat.SERVICE_POINTS, player) - count(Stat.FIRST_SERVES_IN, player)

    fun returnGamesWon(player: Int): Int {
        val opponent = Player.opponentOf(player)
        return count(Stat.SERVICE_GAMES_PLAYED, opponent) - count(Stat.SERVICE_GAMES_WON, opponent)
    }

    fun breakPointsSaved(player: Int): Int {
        val opponent = Player.opponentOf(player)
        return count(Stat.BREAK_POINT_CHANCES, opponent) - count(Stat.BREAK_POINTS_WON, opponent)
    }

    private companion object {
        const val PERCENT = 100
    }
}
