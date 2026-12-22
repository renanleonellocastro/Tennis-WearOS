package io.github.renanleonellocastro.tennis.wear

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.renanleonellocastro.tennis.core.app.Screen
import io.github.renanleonellocastro.tennis.wear.support.TestTennisApplication
import io.github.renanleonellocastro.tennis.wear.support.WatchRule
import io.github.renanleonellocastro.tennis.wear.ui.MainActivity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

/** A practice on the screens: hits, misses, blocks, the menu and the summary. */
@RunWith(AndroidJUnit4::class)
@Config(application = TestTennisApplication::class, qualifiers = "w192dp-h192dp-round-watch")
class PracticeFlowTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()
    private val watch by lazy { WatchRule(compose) }

    private fun practiceTwoBlocks() {
        watch.tap("Practice")
        repeat(3) { watch.tapHalf("HIT") }
        watch.tapHalf("MISS")
        watch.shows("75%")
        watch.tap("NEXT")
        watch.shows("Block 2")
        watch.tapHalf("MISS")
        watch.tap("UNDO")
        watch.tapHalf("HIT")
        watch.back()
    }

    @Test
    fun `blocks, the menu and saving`() {
        practiceTwoBlocks()
        watch.tap("MORE")
        watch.tap("Pause")
        watch.shows("Paused")
        watch.tap("MORE")
        watch.tap("Resume")
        watch.tap("MORE")
        watch.back()
        watch.tap("MORE")
        watch.tap("End practice")
        watch.shows("Block 1: 3/4 75%")
        watch.shows("Total: 3/4 75%")
        watch.tap("Save")
        watch.shows("Report ready")
        compose.onNodeWithText("Saved!").assertExists()
        assertTrue(watch.app.graph.flow.practice == null)
    }

    @Test
    fun `the summary goes back to practice, and discarding asks first`() {
        practiceTwoBlocks()
        watch.tap("MORE")
        watch.tap("End practice")
        watch.back()
        assertEquals(Screen.Practice, watch.app.graph.flow.screen)
        watch.tap("MORE")
        watch.tap("End practice")
        watch.tap("Discard")
        watch.tap("No")
        watch.tap("Discard")
        watch.tap("Yes")
        watch.shows("Start match")
        compose.onNodeWithText("Discarded").assertExists()
    }
}
