package io.github.renanleonellocastro.tennis.wear

import androidx.compose.ui.test.assert
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.renanleonellocastro.tennis.core.model.Ending
import io.github.renanleonellocastro.tennis.core.model.OutSide
import io.github.renanleonellocastro.tennis.wear.support.TestTennisApplication
import io.github.renanleonellocastro.tennis.wear.support.WatchRule
import io.github.renanleonellocastro.tennis.wear.ui.MainActivity
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

/** A detailed point asks how it ended and where a ball out went. */
@RunWith(AndroidJUnit4::class)
@Config(application = TestTennisApplication::class, qualifiers = "w192dp-h192dp-round-watch")
class DetailedPointTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()
    private val watch by lazy { WatchRule(compose) }

    @Test
    fun `an ace, then an out wide to the left`() {
        watch.tap("Start match")
        watch.tap("Point detail")
        watch.tap("Start")
        watch.tapHalf("ME")
        watch.shows("Point ME")
        watch.find("Ace").assert(hasText("Me"))
        watch.tap("Ace")
        watch.tapHalf("ME")
        watch.find("Out").assert(hasText("Opponent"))
        watch.tap("Out")
        watch.shows("Out Opponent")
        watch.back()
        watch.tap("Out")
        watch.tap("Wide left")
        val entries = watch.app.graph.flow.match!!.session.engine.entries
        assertEquals(2, entries.size)
        assertEquals(OutSide.WIDE_LEFT, entries.last().outSide)
        assertEquals(Ending.ACE, io.github.renanleonellocastro.tennis.core.model.PointEntry.ending(entries.first().word))
    }
}
