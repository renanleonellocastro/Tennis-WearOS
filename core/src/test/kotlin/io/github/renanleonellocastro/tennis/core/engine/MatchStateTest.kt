package io.github.renanleonellocastro.tennis.core.engine

import io.github.renanleonellocastro.tennis.core.model.MatchFormat
import io.github.renanleonellocastro.tennis.core.model.Player
import io.github.renanleonellocastro.tennis.core.support.Play
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class MatchStateTest {
    private val sixAll = "MMMMOOOO".repeat(6)

    @Test
    fun `a game is won at four points with two clear`() {
        val state = Play.state("MMMOOO M")
        assertEquals("AD", ScoreDisplay.pointsText(state, Player.ME))
        assertEquals("40", ScoreDisplay.pointsText(state, Player.OPPONENT))
        assertEquals(1, Play.state("MMMOOO MM").games(Player.ME))
    }

    @Test
    fun `deuce shows forty all`() {
        val state = Play.state("MMMOOO")
        assertEquals("40", ScoreDisplay.pointsText(state, Player.ME))
        assertEquals("15", ScoreDisplay.pointsText(Play.state("M"), Player.ME))
        assertEquals("40", ScoreDisplay.pointsText(Play.state("MMMOOO MO"), Player.ME))
    }

    @Test
    fun `no advantage gives the game on the deciding point`() {
        val state = Play.state("MMMOOOO", Play.config(noAd = true))
        assertEquals(1, state.games(Player.OPPONENT))
    }

    @Test
    fun `the serve and the ends change with the games`() {
        val state = Play.state("MMMM")
        assertEquals(Player.OPPONENT, state.server)
        assertTrue(state.isChangeOfEndsDue)
        assertEquals(CourtEnd.FAR, state.endOf(Player.ME))
        assertEquals(CourtEnd.NEAR, state.endOf(Player.OPPONENT))
        assertFalse(Play.state("MMMM O").isChangeOfEndsDue)
    }

    @Test
    fun `the serve side follows the points of the game`() {
        assertEquals(ServeSide.DEUCE, Play.state("").serveSide)
        assertEquals(ServeSide.AD, Play.state("M").serveSide)
    }

    @Test
    fun `a first fault waits for the second serve and a second one is a double fault`() {
        val engine = Play.engine("F")
        assertTrue(engine.state.isSecondServe)
        assertEquals(Outcome.FAULT, engine.lastOutcome)
        Play.play(engine, "F")
        assertEquals(1, engine.state.points(Player.OPPONENT))
        assertFalse(engine.state.isSecondServe)
    }

    @Test
    fun `six games all is decided by a tie break to seven`() {
        val state = Play.state(sixAll)
        assertTrue(state.isTieBreak)
        assertEquals("0", ScoreDisplay.pointsText(state, Player.ME))
        val after = Play.state(sixAll + "MMMMMOOOOOMM")
        assertEquals(1, after.sets(Player.ME))
        assertEquals(listOf(7, 6), after.finishedSets[0].games)
        assertEquals(7, after.finishedSets[0].tieBreakPoints(Player.ME))
        assertEquals(5, after.finishedSets[0].tieBreakPoints(Player.OPPONENT))
    }

    @Test
    fun `the serve passes after the first tie break point and then every two`() {
        assertEquals(Player.ME, Play.state(sixAll).server)
        assertEquals(Player.OPPONENT, Play.state(sixAll + "M").server)
        assertEquals(Player.OPPONENT, Play.state(sixAll + "MM").server)
        assertEquals(Player.ME, Play.state(sixAll + "MMO").server)
    }

    @Test
    fun `the ends change every six tie break points`() {
        assertTrue(Play.state(sixAll + "MMMOOO").isChangeOfEndsDue)
        assertFalse(Play.state(sixAll + "MMMOO").isChangeOfEndsDue)
    }

    @Test
    fun `a set won by two games has no tie break points`() {
        val state = Play.state(Play.games('M', 6))
        assertNull(state.finishedSets[0].tieBreakPoints(Player.ME))
        assertFalse(state.finishedSets[0].isDecidedByTieBreak)
    }

    @Test
    fun `best of three ends when a player wins two sets`() {
        val state = Play.state(Play.games('M', 12))
        assertTrue(state.isFinished)
        assertEquals(Player.ME, state.winner)
        assertFalse(state.isChangeOfEndsDue)
        assertFalse(state.hasGamePoint(Player.ME))
    }

    @Test
    fun `a match tie break to ten replaces the third set`() {
        val config = Play.config(MatchFormat.BEST_OF_3_MATCH_TIE_BREAK)
        val state = Play.state(Play.games('M', 6) + Play.games('O', 6), config)
        assertTrue(state.isTieBreak)
        assertFalse(Play.state("M".repeat(7), Play.config(MatchFormat.TIE_BREAK_ONLY)).isFinished)
        assertTrue(Play.state(Play.games('M', 6) + Play.games('O', 6) + "M".repeat(10), config).isFinished)
    }

    @Test
    fun `a pro set goes to eight games and a tie break only match to ten points`() {
        assertEquals(0, Play.state(Play.games('M', 7), Play.config(MatchFormat.PRO_SET)).finishedSets.size)
        assertTrue(Play.state(Play.games('M', 8), Play.config(MatchFormat.PRO_SET)).isFinished)
        val tieBreak = Play.state("M".repeat(10), Play.config(MatchFormat.TIE_BREAK_ONLY))
        assertTrue(tieBreak.isFinished)
        assertEquals(listOf(1, 0), tieBreak.finishedSets[0].games)
    }

    @Test
    fun `game, break, set and match points are flagged`() {
        val breakPoint = Play.state("OOO")
        assertTrue(breakPoint.hasBreakPoint(Player.OPPONENT))
        assertFalse(breakPoint.hasBreakPoint(Player.ME))
        val setPoint = Play.state(Play.games('M', 5) + "MMM")
        assertTrue(setPoint.hasSetPoint(Player.ME))
        assertFalse(setPoint.hasMatchPoint(Player.ME))
        assertTrue(Play.state(Play.games('M', 11) + "MMM").hasMatchPoint(Player.ME))
        assertFalse(Play.state(sixAll + "OOOOOO").hasBreakPoint(Player.OPPONENT))
    }

    @Test
    fun `a set at five games all needs two clear games`() {
        val state = Play.state("MMMMOOOO".repeat(5) + Play.game('M'))
        assertEquals(6, state.games(Player.ME))
        assertEquals(0, state.sets(Player.ME))
        assertEquals(12, Play.state(Play.games('M', 6) + Play.games('O', 6)).gamesPlayed())
    }
}
