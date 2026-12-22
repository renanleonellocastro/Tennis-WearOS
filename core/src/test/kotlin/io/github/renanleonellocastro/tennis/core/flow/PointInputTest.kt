package io.github.renanleonellocastro.tennis.core.flow

import io.github.renanleonellocastro.tennis.core.engine.Outcome
import io.github.renanleonellocastro.tennis.core.model.Ending
import io.github.renanleonellocastro.tennis.core.model.MatchSetup
import io.github.renanleonellocastro.tennis.core.model.OutSide
import io.github.renanleonellocastro.tennis.core.model.Player
import io.github.renanleonellocastro.tennis.core.session.SessionFactory
import io.github.renanleonellocastro.tennis.core.support.FakeTime
import io.github.renanleonellocastro.tennis.core.support.MemoryStore
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class PointInputTest {
    private fun input(isDetailed: Boolean) =
        PointInput(SessionFactory(FakeTime(), MemoryStore()).newMatch(MatchSetup(isDetailed = isDetailed)))

    @Test
    fun `simple mode logs the point at once`() {
        val input = input(isDetailed = false)
        assertEquals(Outcome.POINT, input.pointFor(Player.ME))
        assertEquals(PointStep.Idle, input.step)
    }

    @Test
    fun `detailed mode asks how the point ended and offers an ace only to the server`() {
        val input = input(isDetailed = true)
        assertNull(input.pointFor(Player.ME))
        assertEquals(PointStep.HowItEnded(Player.ME, listOf(Ending.ERROR_OUT, Ending.ERROR_NET, Ending.WINNER, Ending.ACE)), input.step)
        input.back()
        input.pointFor(Player.OPPONENT)
        assertEquals(PointStep.HowItEnded(Player.OPPONENT, listOf(Ending.ERROR_OUT, Ending.ERROR_NET, Ending.WINNER)), input.step)
        assertEquals(Outcome.POINT, input.chooseEnding(Ending.WINNER))
        assertEquals(PointStep.Idle, input.step)
    }

    @Test
    fun `a ball out asks where it went, seen by the player who hit it`() {
        val input = input(isDetailed = true)
        input.pointFor(Player.ME)
        assertNull(input.chooseEnding(Ending.ERROR_OUT))
        assertEquals(PointStep.WhereOut(Player.ME, Player.OPPONENT), input.step)
        input.back()
        assertEquals(Player.ME, (input.step as PointStep.HowItEnded).winner)
        input.chooseEnding(Ending.ERROR_OUT)
        assertEquals(Outcome.POINT, input.chooseOutSide(OutSide.LONG))
        assertEquals(PointStep.Idle, input.step)
    }
}
