package io.github.renanleonellocastro.tennis.core.app

import io.github.renanleonellocastro.tennis.core.flow.Notice
import io.github.renanleonellocastro.tennis.core.session.ExerciseReading
import io.github.renanleonellocastro.tennis.core.support.FakePorts
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

/** The practice screens driven through their actions. */
class PracticeFlowTest {
    private val fake = FakePorts()
    private val flow = TennisFlow(fake.ports()) {}

    private fun startPractice(): PracticeActions {
        flow.home.startPractice()
        return flow.practice!!.actions
    }

    @Test
    fun `hits, misses, undo and blocks`() {
        val practice = startPractice()
        practice.hit()
        practice.miss()
        practice.undo()
        practice.undo()
        practice.undo()
        practice.nextBlock()
        practice.hit()
        practice.nextBlock()
        practice.miss()
        assertEquals(Screen.Practice, flow.screen)
        assertEquals(2, practice.blockNumber)
        assertEquals(0, practice.hits)
        assertEquals(1, practice.misses)
        assertEquals("0%", practice.rateText)
        assertEquals(listOf(Notice.POINT, Notice.POINT, Notice.UNDO, Notice.UNDO, Notice.POINT, Notice.GAME, Notice.POINT), fake.buzzes)
    }

    @Test
    fun `the rate of the open block is empty before its first shot`() {
        val practice = startPractice()
        assertEquals("", practice.rateText)
        repeat(3) { practice.hit() }
        practice.miss()
        assertEquals("75%", practice.rateText)
    }

    @Test
    fun `the menu pauses, and a press while paused only resumes`() {
        val practice = startPractice()
        practice.openMenu()
        assertEquals(Screen.PracticeMenu, flow.screen)
        practice.togglePause()
        assertTrue(practice.isPaused)
        practice.hit()
        assertEquals(0, practice.hits)
        assertEquals(listOf(Notice.GAME), fake.buzzes)
        practice.togglePause()
        practice.togglePause()
        practice.miss()
        practice.nextBlock()
        practice.undo()
        assertEquals(listOf("start gps=false", "pause", "resume", "pause", "resume"), fake.calls)
    }

    @Test
    fun `ending shows the summary, back goes on with the practice`() {
        val practice = startPractice()
        practice.hit()
        flow.onReading(ExerciseReading(heartRate = 123))
        practice.end()
        assertEquals(Screen.PracticeSummary, flow.screen)
        assertEquals(1, practice.blocks().size)
        practice.backToPractice()
        assertEquals(Screen.Practice, flow.screen)
        assertEquals(123, practice.heartRate)
        assertEquals(0, practice.timerSeconds)
    }

    @Test
    fun `saving makes the share link, discarding asks first`() {
        val practice = startPractice()
        practice.end()
        practice.askDiscard()
        assertEquals(Screen.ConfirmDiscard, flow.screen)
        practice.backToSummary()
        practice.save()
        assertEquals(Screen.Share(fake.settings.lastLink!!), flow.screen)
        assertEquals(Farewell.SAVED, flow.farewell)
        assertEquals(fake.settings.lastWorkout!!, flow.share.workout)
        assertNull(flow.practice)
        startPractice().confirmDiscard()
        assertEquals(Screen.Home, flow.screen)
        assertEquals(Farewell.DISCARDED, flow.farewell)
    }
}
