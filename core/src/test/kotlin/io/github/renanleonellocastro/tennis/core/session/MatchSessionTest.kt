package io.github.renanleonellocastro.tennis.core.session

import io.github.renanleonellocastro.tennis.core.engine.Outcome
import io.github.renanleonellocastro.tennis.core.model.Ending
import io.github.renanleonellocastro.tennis.core.model.MatchFormat
import io.github.renanleonellocastro.tennis.core.model.MatchSetup
import io.github.renanleonellocastro.tennis.core.model.MatchTags
import io.github.renanleonellocastro.tennis.core.model.Player
import io.github.renanleonellocastro.tennis.core.support.FakeTime
import io.github.renanleonellocastro.tennis.core.support.MemoryStore
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class MatchSessionTest {
    private val time = FakeTime()
    private val store = MemoryStore()
    private val factory = SessionFactory(time, store)

    private fun session(format: MatchFormat = MatchFormat.BEST_OF_3) = factory.newMatch(MatchSetup(format))

    private fun MatchSession.games(player: Int, count: Int) = repeat(count) { awardGame(player) }

    @Suppress("UNCHECKED_CAST")
    private fun MatchSession.setsPart(): List<List<Int?>> = snapshot(MatchTags()).kindPart["sets"] as List<List<Int?>>

    @Test
    fun `stores the match after every change`() {
        val session = session()
        val saves = store.saves
        session.point(Player.ME)
        session.fault()
        session.undo()
        session.pause()
        session.resume()
        assertEquals(saves + 5, store.saves)
        assertEquals(1, store.match!!.entries.size)
    }

    @Test
    fun `stamps entries with the match clock, the activity clock and the heart rate`() {
        val session = session()
        time.advanceSeconds(30)
        session.recorder.onReading(ExerciseReading(heartRate = 140))
        session.pause()
        time.advanceSeconds(10)
        session.resume()
        session.point(Player.ME)
        assertEquals(40, session.engine.entries.single().activitySeconds)
        assertTrue(session.isPaused.not())
    }

    @Test
    fun `a refused point logs nothing and returns no outcome`() {
        val session = session()
        assertNull(session.point(Player.OPPONENT, Ending.ACE))
        assertEquals(Outcome.POINT, session.point(Player.ME, Ending.ACE))
    }

    @Test
    fun `keeps the movement of each set and of the open one`() {
        val session = session()
        session.games(Player.ME, 6)
        assertEquals(1, session.setsPart().size)
        session.point(Player.ME)
        assertEquals(2, session.setsPart().size)
    }

    @Test
    fun `an undo across the end of a set forgets that set end`() {
        val session = session()
        session.games(Player.ME, 6)
        assertTrue(session.undo())
        assertEquals(1, session.setsPart().size)
        assertTrue(session.undoGame())
        assertFalse(session.engine.state.finishedSets.isNotEmpty())
    }

    @Test
    fun `a finished match has no open set`() {
        val session = session(MatchFormat.ONE_SET)
        session.games(Player.OPPONENT, 6)
        assertNull(session.awardGame(Player.ME))
        assertEquals(1, session.setsPart().size)
    }

    @Test
    fun `a stored match comes back with its log, set ends and clocks`() {
        val first = session()
        time.advanceSeconds(100)
        first.games(Player.ME, 6)
        val resumed = factory.resumedMatch(store.load()!!)
        assertEquals(first.engine.entries, resumed.engine.entries)
        assertEquals(first.stored().setEnds, resumed.stored().setEnds)
        assertEquals(100, resumed.recorder.clock.elapsedSeconds())
        assertNotNull(resumed.snapshot(MatchTags()))
    }

    @Test
    fun `the stored match survives a round trip through text and a damaged one is dropped`() {
        val session = session()
        session.point(Player.ME)
        val stored = session.stored()
        assertEquals(stored, StoredMatchCodec.decode(StoredMatchCodec.encode(stored)))
        assertNull(StoredMatchCodec.decode("{"))
        val broken = StoredMatchCodec.encode(stored).replace(""""clock":[0,0]""", """"clock":[]""")
        assertNull(StoredMatchCodec.decode(broken))
    }
}
