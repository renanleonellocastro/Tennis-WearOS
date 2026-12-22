package io.github.renanleonellocastro.tennis.wear

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.renanleonellocastro.tennis.wear.support.TestTennisApplication
import io.github.renanleonellocastro.tennis.wear.support.WatchRule
import io.github.renanleonellocastro.tennis.wear.ui.MainActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

/** The QR code of the report link, and the advice to use the phone when the link is too long for one. */
@RunWith(AndroidJUnit4::class)
@Config(application = TestTennisApplication::class, qualifiers = "w192dp-h192dp-round-watch")
class CodeScreenTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()
    private val watch by lazy { WatchRule(compose) }

    private fun showCodeOf(link: String) = compose.runOnUiThread { watch.app.graph.flow.share.showCode(link) }

    @Test
    fun `a short link becomes a code`() {
        showCodeOf("https://renanleonellocastro.github.io/Tennis/#r=abc")
        compose.onNodeWithContentDescription("Show QR code").assertExists()
    }

    @Test
    fun `a link too long for a code sends the player to the phone`() {
        showCodeOf("https://renanleonellocastro.github.io/Tennis/#r=" + "a".repeat(5_000))
        watch.shows("Too long for a code. Open it on the phone.")
    }
}
