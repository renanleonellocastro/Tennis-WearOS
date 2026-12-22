package io.github.renanleonellocastro.tennis.core.engine

import io.github.renanleonellocastro.tennis.core.model.Ending
import io.github.renanleonellocastro.tennis.core.model.OutSide
import io.github.renanleonellocastro.tennis.core.model.Player
import io.github.renanleonellocastro.tennis.core.model.PointEntry
import io.github.renanleonellocastro.tennis.core.support.Play
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class MatchEngineTest {
    @Test
    fun `an ace is refused for the receiver`() {
        val engine = Play.engine("")
        assertFalse(engine.point(Player.OPPONENT, Ending.ACE, Play.STAMP))
        assertTrue(engine.point(Player.ME, Ending.ACE, Play.STAMP))
        assertEquals(Outcome.POINT, engine.lastOutcome)
    }

    @Test
    fun `an entry keeps its word, out side and activity time`() {
        val engine = Play.engine("")
        engine.point(Player.ME, Ending.ERROR_OUT, Play.STAMP, OutSide.WIDE_LEFT)
        val entry = engine.entries.single()
        assertEquals(PointEntry.point(Player.ME, Ending.ERROR_OUT, 10, 120), entry.word)
        assertEquals(OutSide.WIDE_LEFT, entry.outSide)
        assertEquals(12, entry.activitySeconds)
    }

    @Test
    fun `undo removes the last entry and replays the log`() {
        val engine = Play.engine("MMMM")
        assertTrue(engine.undo())
        assertEquals(0, engine.state.games(Player.ME))
        assertEquals(3, engine.state.points(Player.ME))
        assertFalse(Play.engine("").undo())
    }

    @Test
    fun `truncate refuses a size that removes nothing`() {
        val engine = Play.engine("MM")
        assertFalse(engine.truncate(2))
        assertFalse(engine.truncate(-1))
        assertTrue(engine.truncate(0))
        assertTrue(engine.entries.isEmpty())
    }

    @Test
    fun `a finished match takes no more entries`() {
        val engine = Play.engine(Play.games('M', 12))
        assertFalse(engine.fault(Play.STAMP))
        assertFalse(engine.point(Player.ME, Ending.NONE, Play.STAMP))
    }

    @Test
    fun `entries stored past the end of the match are ignored on replay`() {
        val finished = Play.engine(Play.games('M', 12)).entries
        val extra = LoggedEntry(PointEntry.point(Player.OPPONENT, Ending.NONE, 1, null))
        val engine = MatchEngine(Play.config(), finished + extra)
        assertEquals(Player.ME, engine.state.winner)
    }

    @Test
    fun `the game start points at the game in progress, or the one before it when it is empty`() {
        assertEquals(4, Play.engine("MMMM O").gameStart())
        assertEquals(0, Play.engine("MMMM").gameStart())
        assertEquals(0, Play.engine("").gameStart())
    }
}
