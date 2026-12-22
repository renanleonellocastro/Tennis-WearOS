package io.github.renanleonellocastro.tennis.wear.support

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.hasScrollToIndexAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.rules.ActivityScenarioRule

typealias WatchComposeRule = AndroidComposeTestRule<ActivityScenarioRule<io.github.renanleonellocastro.tennis.wear.ui.MainActivity>, io.github.renanleonellocastro.tennis.wear.ui.MainActivity>

/** Taps the way a player does: scrolls a list to the button first when it is off screen. */
class WatchRule(private val rule: WatchComposeRule) {
    val app: TestTennisApplication get() = ApplicationProvider.getApplicationContext()
    val activity: ComponentActivity get() = rule.activity

    fun tap(text: String) = find(text).performClick()

    fun tapHalf(description: String) = rule.onNodeWithContentDescription(description).performClick()

    fun find(text: String, isPart: Boolean = false): SemanticsNodeInteraction {
        rule.waitForIdle()
        val list = rule.onAllNodes(hasScrollToIndexAction()).fetchSemanticsNodes()
        if (list.isNotEmpty()) rule.onNode(hasScrollToIndexAction()).performScrollToNode(hasText(text, isPart))
        return rule.onNode(hasText(text, isPart))
    }

    fun shows(text: String, isPart: Boolean = false) = find(text, isPart).assertExists()

    fun back() {
        rule.waitForIdle()
        rule.runOnUiThread { activity.onBackPressedDispatcher.onBackPressed() }
        rule.waitForIdle()
    }
}
