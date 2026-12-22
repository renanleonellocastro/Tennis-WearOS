package io.github.renanleonellocastro.tennis.core.engine

import io.github.renanleonellocastro.tennis.core.model.Player
import io.github.renanleonellocastro.tennis.core.support.Play
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class ScoreFixerTest {
    @Test
    fun `undo game removes the game in progress`() {
        val engine = Play.engine("MMMM OO")
        assertTrue(ScoreFixer(engine).undoGame())
        assertEquals(4, engine.entries.size)
        assertTrue(ScoreFixer(engine).undoGame())
        assertTrue(engine.entries.isEmpty())
        assertFalse(ScoreFixer(engine).undoGame())
    }

    @Test
    fun `award game logs plain points until the game closes`() {
        val engine = Play.engine("OO")
        assertTrue(ScoreFixer(engine).awardGame(Player.ME, Play.STAMP))
        assertEquals(1, engine.state.games(Player.ME))
        assertEquals(6, engine.entries.size)
    }

    @Test
    fun `award game does nothing once the match is over`() {
        val engine = Play.engine(Play.games('M', 12))
        assertFalse(ScoreFixer(engine).awardGame(Player.OPPONENT, Play.STAMP))
    }
}
