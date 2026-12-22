package io.github.renanleonellocastro.tennis.core.practice

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class PracticeTest {
    private val start = MotionStamp(0, 100, 50)

    @Test
    fun `counts hits and misses of the open block`() {
        val log = PracticeLog(start)
        log.hit()
        log.hit()
        log.miss()
        assertEquals(2, log.hits)
        assertEquals(1, log.misses)
        assertTrue(log.undo())
        assertEquals(0, log.misses)
        assertEquals(1, log.blockNumber)
    }

    @Test
    fun `an empty block neither closes nor undoes`() {
        val log = PracticeLog(start)
        assertFalse(log.undo())
        assertFalse(log.closeBlock(start))
        assertTrue(log.blocks(start).isEmpty())
    }

    @Test
    fun `a closed block keeps its time, steps and meters`() {
        val log = PracticeLog(start)
        log.hit()
        assertTrue(log.closeBlock(MotionStamp(60, 140, 80)))
        log.miss()
        val blocks = log.blocks(MotionStamp(100, 150, 85))
        assertEquals(listOf(PracticeBlock(1, 0, 60, 40, 30), PracticeBlock(0, 1, 40, 10, 5)), blocks)
        assertEquals(1, log.closedBlocks.size)
        assertEquals(2, log.blockNumber)
    }

    @Test
    fun `the success rate is rounded and absent without shots`() {
        assertEquals(67, PracticeBlock(2, 1, 0, null, null).successPercent)
        assertNull(PracticeBlock(0, 0, 0, null, null).successPercent)
        assertEquals(3, PracticeBlock(2, 1, 0, null, null).shots)
    }

    @Test
    fun `movement without a reading at the end is unknown, without one at the start counts from zero`() {
        assertNull(MotionSplit.steps(start, MotionStamp(1, null, null)))
        assertEquals(30, MotionSplit.meters(MotionStamp(0, null, null), MotionStamp(1, null, 30)))
    }
}
