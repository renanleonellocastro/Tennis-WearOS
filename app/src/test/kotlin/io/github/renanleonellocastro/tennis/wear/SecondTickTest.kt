package io.github.renanleonellocastro.tennis.wear

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.wear.compose.material.Text
import io.github.renanleonellocastro.tennis.wear.ui.common.EverySecond
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/** The clock on screen moves once a second. */
@RunWith(AndroidJUnit4::class)
class SecondTickTest {
    @get:Rule
    val compose = createComposeRule()

    @Test
    fun `the tick grows once a second`() {
        compose.mainClock.autoAdvance = false
        compose.setContent { EverySecond { tick -> Text("tick $tick") } }
        compose.mainClock.advanceTimeBy(3_500)
        compose.onNodeWithText("tick 3").assertExists()
    }
}
