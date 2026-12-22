package io.github.renanleonellocastro.tennis.core.engine

import io.github.renanleonellocastro.tennis.core.model.Ending
import io.github.renanleonellocastro.tennis.core.model.Player
import io.github.renanleonellocastro.tennis.core.support.Play
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class StatisticsTest {
    private fun stamp(time: Int, heartRate: Int? = 140) = EntryStamp(time, time, heartRate)

    @Test
    fun `counts the serve of both players`() {
        val engine = Play.engine("F M F F M M M")
        val statistics = engine.statistics
        assertEquals(5, statistics.count(Stat.SERVICE_POINTS, Player.ME))
        assertEquals(3, statistics.count(Stat.FIRST_SERVES_IN, Player.ME))
        assertEquals(1, statistics.count(Stat.DOUBLE_FAULTS, Player.ME))
        assertEquals(1, statistics.count(Stat.SECOND_SERVE_POINTS_WON, Player.ME))
        assertEquals(3, statistics.count(Stat.FIRST_SERVE_POINTS_WON, Player.ME))
        assertEquals(60, statistics.firstServePercent(Player.ME))
        assertEquals(0, statistics.firstServePercent(Player.OPPONENT))
        assertEquals(2, statistics.secondServePoints(Player.ME))
    }

    @Test
    fun `credits winners and aces to the winner and errors to the loser`() {
        val engine = Play.engine("")
        engine.point(Player.ME, Ending.ACE, Play.STAMP)
        engine.point(Player.ME, Ending.ERROR_NET, Play.STAMP)
        engine.point(Player.OPPONENT, Ending.WINNER, Play.STAMP)
        engine.point(Player.OPPONENT, Ending.ERROR_OUT, Play.STAMP)
        val statistics = engine.statistics
        assertEquals(1, statistics.count(Stat.ACES, Player.ME))
        assertEquals(1, statistics.count(Stat.ERRORS_NET, Player.OPPONENT))
        assertEquals(1, statistics.count(Stat.WINNERS, Player.OPPONENT))
        assertEquals(1, statistics.count(Stat.ERRORS_OUT, Player.ME))
    }

    @Test
    fun `counts break points, service games and runs`() {
        val statistics = Play.engine("OOOO MMMM OOOM").statistics
        assertEquals(2, statistics.count(Stat.BREAK_POINT_CHANCES, Player.OPPONENT))
        assertEquals(1, statistics.count(Stat.BREAK_POINTS_WON, Player.OPPONENT))
        assertEquals(1, statistics.count(Stat.BREAK_POINTS_WON, Player.ME))
        assertEquals(0, statistics.count(Stat.SERVICE_GAMES_WON, Player.OPPONENT))
        assertEquals(1, statistics.returnGamesWon(Player.OPPONENT))
        assertEquals(1, statistics.breakPointsSaved(Player.ME))
        assertEquals(0, statistics.breakPointsSaved(Player.OPPONENT))
        assertEquals(4, statistics.count(Stat.LONGEST_RUN, Player.ME))
        assertEquals(4, statistics.count(Stat.LONGEST_RUN, Player.OPPONENT))
    }

    @Test
    fun `tie break games are not service games`() {
        val statistics = Play.engine("MMMMOOOO".repeat(6) + "M".repeat(7)).statistics
        assertEquals(6, statistics.count(Stat.SERVICE_GAMES_PLAYED, Player.ME))
        assertEquals(13, statistics.times.gameCount)
    }

    @Test
    fun `times games and points on the match clock`() {
        val engine = Play.engine("")
        listOf(10, 30, 50, 70).forEach { engine.point(Player.ME, Ending.NONE, stamp(it)) }
        listOf(100, 200, 300, 400).forEach { engine.point(Player.OPPONENT, Ending.NONE, stamp(it)) }
        val times = engine.statistics.times
        assertEquals(2, times.gameCount)
        assertEquals(200, times.averageGameSeconds())
        assertEquals(330, times.longestGameSeconds)
        assertEquals(390 / 7.0, times.averageSecondsBetweenPoints())
    }

    @Test
    fun `averages the heart rate of the deciding points that carried one`() {
        val engine = Play.engine("")
        repeat(3) { engine.point(Player.OPPONENT, Ending.NONE, stamp(it, 150)) }
        engine.point(Player.OPPONENT, Ending.NONE, stamp(4, 161))
        engine.point(Player.ME, Ending.NONE, stamp(5, null))
        assertEquals(161, engine.statistics.times.averageDecidingHeartRate())
    }

    @Test
    fun `an empty match has no averages`() {
        val times = Play.engine("").statistics.times
        assertEquals(0, times.averageGameSeconds())
        assertEquals(0.0, times.averageSecondsBetweenPoints())
        assertNull(times.averageDecidingHeartRate())
    }
}
