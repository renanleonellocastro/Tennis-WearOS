package io.github.renanleonellocastro.tennis.core.session

import io.github.renanleonellocastro.tennis.core.share.Snapshot
import io.github.renanleonellocastro.tennis.core.support.FakeTime
import io.github.renanleonellocastro.tennis.core.support.MemoryStore
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class PracticeSessionTest {
    @Test
    fun `counts blocks on the activity clock`() {
        val time = FakeTime()
        val practice = SessionFactory(time, MemoryStore()).newPractice()
        practice.hit()
        practice.miss()
        assertTrue(practice.undo())
        time.advanceSeconds(20)
        assertTrue(practice.closeBlock())
        practice.pause()
        assertTrue(practice.isPaused)
        practice.resume()
        assertFalse(practice.isPaused)
        assertEquals(20, practice.blocks().single().durationSeconds)
        assertEquals(Snapshot.KIND_PRACTICE, practice.snapshot().kind)
    }
}
