package io.github.renanleonellocastro.tennis.core.flow

import io.github.renanleonellocastro.tennis.core.engine.CourtEnd
import io.github.renanleonellocastro.tennis.core.engine.Outcome
import io.github.renanleonellocastro.tennis.core.engine.ServeSide
import io.github.renanleonellocastro.tennis.core.model.Ending
import io.github.renanleonellocastro.tennis.core.model.MatchFormat
import io.github.renanleonellocastro.tennis.core.model.Player
import io.github.renanleonellocastro.tennis.core.support.Play
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class ScoreboardTest {
    private val sixAll = "MMMMOOOO".repeat(6)

    @Test
    fun `the scoreboard shows points, serve and ends`() {
        val board = Scoreboard.of(Play.state("MMMM MF"))
        assertEquals("1-0", board.setScore)
        assertEquals(listOf("0", "15"), board.points.reversed())
        assertEquals(Player.OPPONENT, board.server)
        assertEquals(true, board.isSecondServe)
        assertEquals(ServeSide.AD, board.serveSide)
        assertEquals(CourtEnd.FAR, board.myEnd)
        assertEquals(false, board.isFinished)
        assertEquals(ServeMark.NONE, board.serveMark(Player.ME))
        assertEquals(ServeMark.SECOND, board.serveMark(Player.OPPONENT))
        assertEquals(ServeMark.FIRST, Scoreboard.of(Play.state("")).serveMark(Player.ME))
    }

    @Test
    fun `the mini court puts the server and both players on the side of the serve`() {
        val start = Scoreboard.of(Play.state("")).court
        assertEquals(MiniCourt(CourtSpot(isNear = true, isRight = true), CourtSpot(true, true), CourtSpot(false, false)), start)
        val afterChange = Scoreboard.of(Play.state("MMMM M")).court
        assertEquals(CourtSpot(isNear = true, isRight = false), afterChange.serve)
        assertEquals(CourtSpot(isNear = false, isRight = true), afterChange.me)
        assertEquals(CourtSpot(isNear = true, isRight = false), afterChange.opponent)
    }

    @Test
    fun `a notice shows for four seconds, the change of ends until the next entry`() {
        assertEquals(Notice.VISIBLE_MILLIS, Notice.GAME.visibleMillis)
        assertNull(Notice.CHANGE_ENDS.visibleMillis)
    }

    @Test
    fun `the hitter of the last ball is the winner, or the loser for an error`() {
        val step = PointStep.HowItEnded(Player.ME, emptyList())
        assertEquals(Player.ME, step.hitterOf(Ending.WINNER))
        assertEquals(Player.OPPONENT, step.hitterOf(Ending.ERROR_NET))
    }

    @Test
    fun `the score text lists closed sets with tie breaks and the open set`() {
        assertEquals("0-0", ScoreText.of(Play.state("")))
        assertEquals("6-0", ScoreText.of(Play.state(Play.games('M', 6))))
        assertEquals("6-0 0-0", ScoreText.of(Play.state(Play.games('M', 6) + "M")))
        assertEquals("7-6(7-0) 6-0", ScoreText.of(Play.state(sixAll + "M".repeat(7) + Play.games('M', 6))))
        assertEquals("1-0(10-0)", ScoreText.of(Play.state("M".repeat(10), Play.config(MatchFormat.TIE_BREAK_ONLY))))
    }

    @Test
    fun `the pressure call names the biggest stake`() {
        assertEquals(PressureCall(Pressure.BREAK_POINT, Player.OPPONENT), PressureCall.of(Play.state("OOO")))
        assertEquals(Tone.OPPONENT, PressureCall.of(Play.state("OOO"))!!.tone)
        assertEquals(Tone.ME, PressureCall.of(Play.state(Play.games('M', 5) + "MMM"))!!.tone)
        assertEquals(PressureCall(Pressure.SET_POINT, Player.ME), PressureCall.of(Play.state(Play.games('M', 5) + "MMM")))
        assertEquals(PressureCall(Pressure.MATCH_POINT, Player.ME), PressureCall.of(Play.state(Play.games('M', 11) + "MMM")))
        assertNull(PressureCall.of(Play.state("M")))
    }

    @Test
    fun `the notice is the biggest event of an entry`() {
        val board = { script: String -> Play.engine(script).let { Notice.of(it.lastOutcome, it.state) } }
        assertEquals(Notice.FAULT, board("F"))
        assertEquals(Notice.POINT, board("M"))
        assertEquals(Notice.CHANGE_ENDS, board("MMMM"))
        assertEquals(Notice.GAME, board("MMMM OOOO"))
        assertEquals(Notice.SET, board(Play.games('M', 6)))
        assertEquals(Notice.MATCH_OVER, board(Play.games('M', 12)))
        assertEquals(Outcome.POINT, Play.engine("M").lastOutcome)
    }

    @Test
    fun `clock texts switch to hours from an hour on`() {
        assertEquals("0:05", ClockText.of(5))
        assertEquals("12:05", ClockText.of(725))
        assertEquals("1:02:05", ClockText.of(3725))
    }
}
