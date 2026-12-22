package io.github.renanleonellocastro.tennis.core.app

import io.github.renanleonellocastro.tennis.core.flow.Notice
import io.github.renanleonellocastro.tennis.core.flow.PointStep
import io.github.renanleonellocastro.tennis.core.flow.Tone
import io.github.renanleonellocastro.tennis.core.model.Ending
import io.github.renanleonellocastro.tennis.core.model.MatchFormat
import io.github.renanleonellocastro.tennis.core.model.MatchKind
import io.github.renanleonellocastro.tennis.core.model.OutSide
import io.github.renanleonellocastro.tennis.core.model.Player
import io.github.renanleonellocastro.tennis.core.model.Surface
import io.github.renanleonellocastro.tennis.core.session.ExerciseReading
import io.github.renanleonellocastro.tennis.core.share.ShareLink
import io.github.renanleonellocastro.tennis.core.support.FakePorts
import io.github.renanleonellocastro.tennis.core.workout.WorkoutLink
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

/** The app driven through its actions, as the screens drive it, with fake platform ports. */
class TennisFlowTest {
    private val fake = FakePorts()
    private var changes = 0
    private val flow = TennisFlow(fake.ports()) { changes++ }

    private fun startMatch(format: MatchFormat = MatchFormat.ONE_SET, detailed: Boolean = false): ActiveMatch {
        flow.home.openSetup()
        while (flow.setup.setup.format != format) flow.setup.nextFormat()
        if (detailed) flow.setup.toggleDetail()
        flow.setup.start()
        return flow.match!!
    }

    private fun ActiveMatch.winGames(player: Int, count: Int) = repeat(count) { repeat(4) { play.pointFor(player) } }

    @Test
    fun `the setup rows move to their next option and are remembered`() {
        flow.home.openSetup()
        assertEquals(Screen.Setup, flow.screen)
        flow.setup.toggleAdvantage()
        flow.setup.toggleFirstServer()
        flow.setup.toggleGps()
        repeat(MatchFormat.entries.size) { flow.setup.nextFormat() }
        flow.setup.start()
        assertEquals(Screen.Match, flow.screen)
        assertTrue(fake.settings.setup.isNoAdvantage)
        assertEquals(Player.OPPONENT, fake.settings.setup.firstServer)
        assertEquals(listOf("start gps=true"), fake.calls)
        flow.home.openSetup()
        flow.setup.back()
        assertEquals(Screen.Home, flow.screen)
    }

    @Test
    fun `points, faults and undo buzz and update the scoreboard`() {
        val match = startMatch()
        match.play.pointFor(Player.ME)
        match.play.fault()
        assertEquals(listOf("15", "0"), match.play.scoreboard.points)
        assertTrue(match.play.scoreboard.isSecondServe)
        match.play.back()
        assertEquals(listOf(Notice.POINT, Notice.FAULT, Notice.UNDO), fake.buzzes)
        assertEquals(Notice.UNDO, match.play.notice)
        assertEquals(3, match.play.noticeSerial)
        repeat(2) { match.play.back() }
        assertEquals(4, fake.buzzes.size)
        assertTrue(changes > 0)
    }

    @Test
    fun `a detailed point asks how it ended and where a ball out went`() {
        val match = startMatch(detailed = true)
        match.play.pointFor(Player.OPPONENT)
        assertTrue(match.play.step is PointStep.HowItEnded)
        match.play.chooseEnding(Ending.ERROR_OUT)
        match.play.back()
        match.play.chooseEnding(Ending.ERROR_OUT)
        match.play.chooseOutSide(OutSide.WIDE_RIGHT)
        assertEquals(PointStep.Idle, match.play.step)
        assertEquals(OutSide.WIDE_RIGHT, match.session.engine.entries.single().outSide)
    }

    @Test
    fun `a pause stops the clock and the next press only resumes`() {
        val match = startMatch()
        match.menu.togglePause()
        assertTrue(match.menu.isPaused)
        assertEquals(Tone.PAUSED, match.play.pointsTone(Player.OPPONENT))
        match.play.back()
        match.play.fault()
        assertFalse(match.play.isPaused)
        assertEquals(Tone.OPPONENT, match.play.pointsTone(Player.OPPONENT))
        assertEquals(Tone.ME, match.play.pointsTone(Player.ME))
        assertEquals(listOf(Notice.GAME), fake.buzzes)
        assertTrue(match.session.engine.entries.isEmpty())
        match.play.openMenu()
        match.menu.togglePause()
        match.menu.togglePause()
        assertEquals(listOf("start gps=false", "pause", "resume", "pause", "resume"), fake.calls)
        match.menu.back()
        assertEquals(Screen.Match, flow.screen)
    }

    @Test
    fun `the score can be fixed by games`() {
        val match = startMatch()
        match.menu.openFixScore()
        assertEquals(Screen.FixScore, flow.screen)
        match.menu.awardGame(Player.OPPONENT)
        assertEquals(1, match.session.engine.state.games(Player.OPPONENT))
        match.menu.undoGame()
        assertEquals(0, match.session.engine.state.games(Player.OPPONENT))
        assertEquals(listOf(Notice.CHANGE_ENDS, Notice.GAME), fake.buzzes)
        assertEquals(Notice.GAME, match.play.notice)
        match.menu.undoGame()
        assertEquals(2, fake.buzzes.size)
        assertEquals(Screen.Match, flow.screen)
    }

    @Test
    fun `the last point opens the final score, and back takes it back`() {
        val match = startMatch()
        match.winGames(Player.ME, 6)
        assertEquals(Screen.Final, flow.screen)
        assertEquals(Notice.MATCH_OVER, fake.buzzes.last())
        assertEquals(Player.ME, match.final.winner)
        assertEquals("6-0", match.final.score)
        assertTrue(match.session.isPaused)
        match.final.backToMatch()
        assertEquals(Screen.Match, flow.screen)
        assertFalse(match.session.engine.state.isFinished)
    }

    @Test
    fun `ending a match early asks first and back from it keeps every point`() {
        val match = startMatch()
        match.play.pointFor(Player.ME)
        match.menu.askEnd()
        assertEquals(Screen.ConfirmEnd, flow.screen)
        match.menu.confirmEnd()
        assertEquals(Screen.Final, flow.screen)
        match.final.backToMatch()
        assertEquals(1, match.session.engine.entries.size)
    }

    @Test
    fun `saving tags the match, makes the share link and ends the activity`() {
        val match = startMatch()
        match.winGames(Player.ME, 6)
        match.final.save()
        match.final.nextSurface()
        match.final.nextKind()
        assertEquals(Screen.Tags, flow.screen)
        match.final.confirmSave()
        val link = fake.settings.lastLink!!
        assertEquals(Screen.Share(link), flow.screen)
        assertTrue(link.startsWith(ShareLink.VIEWER_URL + ShareLink.FRAGMENT_PREFIX))
        assertEquals(Surface.CLAY, WorkoutLink.parse(flow.share.workout)!!.tags.surface)
        assertEquals(Surface.CLAY, fake.settings.tags.surface)
        assertEquals(MatchKind.MATCH, fake.settings.tags.kind)
        assertNull(flow.match)
        assertNull(fake.store.match)
        assertEquals("end", fake.calls.last())
        assertEquals(Farewell.SAVED, flow.farewell)
        flow.share.done()
        assertNull(flow.farewell)
    }

    @Test
    fun `a session without a workout forgets the workout of the one before`() {
        fake.settings.lastWorkout = "older"
        AppState(fake.ports()) {}.closeWithReport("link", null)
        assertNull(fake.settings.lastWorkout)
        assertEquals("link", fake.settings.lastLink)
    }

    @Test
    fun `the share screen opens the link on the phone or as a code`() {
        flow.share.openOnPhone("link")
        flow.share.saveWorkout("workout")
        flow.share.showCode("link")
        assertEquals(Screen.Code("link"), flow.screen)
        flow.share.backToShare("link")
        assertEquals(Screen.Share("link"), flow.screen)
        flow.share.done()
        assertEquals(Screen.Home, flow.screen)
        assertEquals(listOf("link", "workout"), fake.opened)
    }

    @Test
    fun `the report turns its pages round`() {
        val match = startMatch()
        match.final.openReport()
        assertEquals(Screen.Report(0), flow.screen)
        match.final.turnPage(0, -1)
        assertEquals(Screen.Report(4), flow.screen)
        match.final.turnPage(4, 1)
        assertEquals(Screen.Report(0), flow.screen)
        match.final.backToFinal()
        assertEquals(Screen.Final, flow.screen)
        assertEquals(0, match.final.timerSeconds)
    }

    @Test
    fun `discarding asks first and forgets the match`() {
        val match = startMatch()
        match.final.askDiscard()
        assertEquals(Screen.ConfirmDiscard, flow.screen)
        match.final.confirmDiscard()
        assertEquals(Screen.Home, flow.screen)
        assertEquals(Farewell.DISCARDED, flow.farewell)
        assertFalse(flow.home.hasStoredMatch)
    }

    @Test
    fun `a stored match is offered on the home screen to resume or discard`() {
        startMatch().play.pointFor(Player.ME)
        val restarted = TennisFlow(fake.ports()) {}
        assertTrue(restarted.home.hasStoredMatch)
        restarted.home.resumeMatch()
        assertEquals(1, restarted.match!!.session.engine.entries.size)
        restarted.home.askDiscardStoredMatch()
        assertEquals(Screen.ConfirmDiscardStored, restarted.screen)
        restarted.home.backHome()
        assertTrue(restarted.home.hasStoredMatch)
        restarted.home.askDiscardStoredMatch()
        restarted.home.confirmDiscardStoredMatch()
        assertEquals(Farewell.DISCARDED, restarted.farewell)
        assertFalse(restarted.home.hasStoredMatch)
        restarted.home.resumeMatch()
        assertEquals(Screen.Home, restarted.screen)
    }

    @Test
    fun `a watch without GPS records none, whatever the stored setup says`() {
        flow.home.openSetup()
        flow.setup.toggleGps()
        assertTrue(flow.setup.hasGps)
        fake.hasGps = false
        assertFalse(flow.setup.hasGps)
        flow.setup.start()
        assertEquals(listOf("start gps=false"), fake.calls)
        assertTrue(fake.settings.setup.usesGps)
    }

    @Test
    fun `the about screen shows the version and goes back home`() {
        flow.home.openAbout()
        assertEquals(Screen.About, flow.screen)
        assertEquals(FakePorts.VERSION, flow.home.version)
        flow.home.backHome()
        assertEquals(Screen.Home, flow.screen)
    }

    @Test
    fun `the last report can be opened again`() {
        flow.home.openLastReport()
        assertEquals(Screen.Home, flow.screen)
        fake.settings.lastLink = "last"
        flow.home.openLastReport()
        assertEquals(Screen.Share("last"), flow.screen)
    }

    @Test
    fun `sensor readings reach the session in progress`() {
        flow.onReading(ExerciseReading(heartRate = 99))
        val match = startMatch()
        flow.onReading(ExerciseReading(heartRate = 100))
        assertEquals(100, match.play.heartRate)
        assertEquals(0, match.play.timerSeconds)
        assertEquals(1, match.final.pages().first().rows.size)
        assertEquals(MatchKind.NOT_SET, match.final.tags.kind)
    }
}
