package io.github.renanleonellocastro.tennis.wear

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.swipeRight
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.renanleonellocastro.tennis.core.app.Screen
import io.github.renanleonellocastro.tennis.wear.support.TestTennisApplication
import io.github.renanleonellocastro.tennis.wear.support.WatchRule
import io.github.renanleonellocastro.tennis.wear.ui.MainActivity
import io.github.renanleonellocastro.tennis.wear.ui.match.COURT_TAG
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

/** A whole match on the screens: setup, score, menu, end, save and share. */
@RunWith(AndroidJUnit4::class)
@Config(application = TestTennisApplication::class, qualifiers = "w192dp-h192dp-round-watch")
class MatchFlowTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()
    private val watch by lazy { WatchRule(compose) }
    private val flow get() = watch.app.graph.flow

    private fun startOneSetMatch() {
        watch.tap("Start match")
        watch.tap("Format")
        watch.tap("Format")
        watch.shows("1 set")
        watch.tap("Start")
    }

    @Test
    fun `the setup rows change and start the match`() {
        watch.tap("Start match")
        listOf("Advantage", "Point detail", "Serves first", "GPS").forEach(watch::tap)
        watch.shows("Detailed")
        watch.shows("Opponent")
        watch.tap("Start")
        assertEquals(Screen.Match, flow.screen)
        assertEquals(listOf("start gps=true"), watch.app.exercise.calls)
    }

    @Test
    fun `points, faults and undo on the score`() {
        startOneSetMatch()
        watch.tapHalf("ME")
        watch.tapHalf("OPP")
        compose.onNodeWithTag(COURT_TAG).assertExists()
        watch.tap("FAULT")
        watch.shows("Fault")
        watch.shows("2")
        watch.tap("UNDO")
        watch.shows("Undone")
        compose.mainClock.advanceTimeBy(3_000)
        watch.shows("Undone")
        compose.mainClock.advanceTimeBy(1_500)
        compose.onNodeWithText("Undone").assertDoesNotExist()
        watch.back()
        assertEquals(1, flow.match!!.session.engine.entries.size)
    }

    @Test
    fun `the change of ends stays until the next entry`() {
        startOneSetMatch()
        repeat(4) { watch.tapHalf("ME") }
        compose.mainClock.advanceTimeBy(10_000)
        watch.shows("Change ends")
        watch.tapHalf("ME")
        compose.onNodeWithText("Change ends").assertDoesNotExist()
    }

    @Test
    fun `a watch without GPS has no GPS row`() {
        watch.app.setGps(false)
        watch.tap("Start match")
        watch.shows("Serves first")
        compose.onNodeWithText("GPS").assertDoesNotExist()
    }

    @Test
    fun `the about screen shows the version`() {
        watch.tap("About")
        watch.shows("Tennis ${BuildConfig.VERSION_NAME}")
        watch.back()
        watch.shows("Start match")
    }

    @Test
    fun `a swipe to the right undoes the last point`() {
        startOneSetMatch()
        watch.tapHalf("ME")
        compose.onRoot().performTouchInput { swipeRight(startX = left + 1f, endX = right, durationMillis = 300) }
        compose.waitForIdle()
        assertEquals(0, flow.match!!.session.engine.entries.size)
    }

    @Test
    fun `the menu pauses, fixes the score and ends the match`() {
        startOneSetMatch()
        watch.tap("MORE")
        watch.tap("Pause")
        watch.shows("Paused")
        watch.tapHalf("OPP")
        assertEquals(0, flow.match!!.session.engine.entries.size)
        watch.tap("MORE")
        watch.tap("Pause")
        watch.tap("MORE")
        watch.tap("Resume")
        watch.tap("MORE")
        watch.tap("Fix the score")
        watch.tap("Game for me")
        watch.tap("MORE")
        watch.tap("Fix the score")
        watch.tap("Undo game")
        watch.shows("Game")
        watch.tap("MORE")
        watch.tap("Fix the score")
        watch.tap("Game for opp.")
        watch.shows("0-1")
        watch.tap("MORE")
        watch.back()
        watch.tap("MORE")
        watch.tap("End match")
        watch.tap("No")
        watch.tap("MORE")
        watch.tap("End match")
        watch.tap("Yes")
        watch.shows("Match ended")
    }

    @Test
    fun `a won match is saved with tags and shared`() {
        startOneSetMatch()
        repeat(24) { watch.tapHalf("ME") }
        watch.shows("You won")
        watch.tap("Save")
        watch.tap("Surface")
        watch.tap("Type")
        watch.shows("Clay")
        watch.back()
        watch.tap("Save")
        watch.tap("Save")
        watch.shows("Report ready")
        compose.onNodeWithText("Saved!").assertExists()
        compose.mainClock.advanceTimeBy(2_500)
        compose.onNodeWithText("Saved!").assertDoesNotExist()
        watch.tap("Open on phone")
        watch.shows("Check your phone")
        assertTrue(watch.app.opened.single().startsWith("https://renanleonellocastro.github.io/Tennis/#r="))
        watch.tap("Save to Health Connect")
        assertTrue(watch.app.opened.last().startsWith("tenniswear://workout#w="))
        watch.tap("Show QR code")
        watch.back()
        watch.tap("Done")
        watch.tap("Last report")
        watch.shows("Report ready")
        watch.back()
        watch.shows("Start match")
    }

    @Test
    fun `a lost match shows its statistics page by page and can be discarded`() {
        startOneSetMatch()
        repeat(24) { watch.tapHalf("OPP") }
        watch.shows("You lost")
        watch.tap("Statistics")
        watch.shows("SCORE")
        watch.tap("›")
        watch.shows("SERVE")
        watch.tap("‹")
        watch.tap("‹")
        watch.shows("BODY")
        watch.back()
        watch.tap("Discard")
        watch.tap("No")
        watch.tap("Discard")
        watch.tap("Yes")
        watch.shows("Start match")
    }

    @Test
    fun `back on the final score returns to the match`() {
        startOneSetMatch()
        repeat(24) { watch.tapHalf("ME") }
        watch.back()
        assertEquals(Screen.Match, flow.screen)
        watch.shows("40")
    }
}
