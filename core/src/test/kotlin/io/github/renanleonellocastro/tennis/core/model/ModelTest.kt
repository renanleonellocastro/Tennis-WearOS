package io.github.renanleonellocastro.tennis.core.model

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class ModelTest {
    @Test
    fun `players face each other`() {
        assertEquals(Player.OPPONENT, Player.opponentOf(Player.ME))
        assertEquals(Player.ME, Player.opponentOf(Player.OPPONENT))
    }

    @Test
    fun `an error belongs to the player who lost the point`() {
        assertTrue(Ending.isError(Ending.ERROR_NET))
        assertFalse(Ending.isError(Ending.ACE))
        assertEquals(Player.OPPONENT, Ending.authorOf(Ending.ERROR_OUT, Player.ME))
        assertEquals(Player.ME, Ending.authorOf(Ending.WINNER, Player.ME))
    }

    @Test
    fun `the serve passes every turn from the first server`() {
        val config = MatchSetup(firstServer = Player.OPPONENT).config
        assertEquals(Player.OPPONENT, config.serverAt(0))
        assertEquals(Player.ME, config.serverAt(1))
    }

    @Test
    fun `no advantage games are won by one clear point`() {
        assertEquals(1, MatchConfig(MatchFormat.ONE_SET, true, Player.ME).gameWinMargin)
        assertEquals(2, MatchConfig(MatchFormat.ONE_SET, false, Player.ME).gameWinMargin)
    }

    @Test
    fun `the setup word packs the setup and tags as the activity file does`() {
        val setup = MatchSetup(MatchFormat.PRO_SET, isNoAdvantage = true, isDetailed = true, firstServer = Player.OPPONENT)
        val word = SetupWord.of(setup, MatchTags(Surface.GRASS, MatchKind.FRIENDLY))
        assertEquals(1 or (3 shl 4) or (1 shl 7) or (1 shl 8) or (1 shl 9) or (3 shl 10) or (2 shl 12), word)
        assertEquals(1, SetupWord.of(MatchSetup(), MatchTags()))
    }

    @Test
    fun `the out sides are offered left, right, long and own side`() {
        assertEquals(listOf(OutSide.WIDE_LEFT, OutSide.WIDE_RIGHT, OutSide.LONG, OutSide.OWN_SIDE), OutSide.CHOICES)
        assertEquals(listOf(0, 1, 2, 3), Surface.entries.map { it.code })
        assertEquals(listOf(0, 1, 2), MatchKind.entries.map { it.code })
    }
}
