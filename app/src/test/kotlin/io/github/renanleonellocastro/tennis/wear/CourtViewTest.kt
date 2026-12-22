package io.github.renanleonellocastro.tennis.wear

import android.graphics.Bitmap
import android.graphics.Canvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.renanleonellocastro.tennis.wear.support.TestTennisApplication
import io.github.renanleonellocastro.tennis.wear.support.WatchRule
import io.github.renanleonellocastro.tennis.wear.ui.MainActivity
import io.github.renanleonellocastro.tennis.wear.ui.common.TennisColors
import io.github.renanleonellocastro.tennis.wear.ui.match.COURT_TAG
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/** The mini court is drawn, with the quarter of the server in the color of the ball. */
@RunWith(AndroidJUnit4::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(application = TestTennisApplication::class, qualifiers = "w192dp-h192dp-round-watch")
class CourtViewTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()
    private val watch by lazy { WatchRule(compose) }

    @Test
    fun `the court shows the quarter of the server`() {
        watch.tap("Start match")
        watch.tap("Start")
        repeat(5) { watch.tapHalf("ME") }
        compose.onNodeWithTag(COURT_TAG).assertExists()
        val screen = watch.activity.window.decorView
        val bitmap = Bitmap.createBitmap(screen.width, screen.height, Bitmap.Config.ARGB_8888)
        compose.runOnUiThread { screen.draw(Canvas(bitmap)) }
        val pixels = IntArray(bitmap.width * bitmap.height).also { bitmap.getPixels(it, 0, bitmap.width, 0, 0, bitmap.width, bitmap.height) }
        assertTrue(pixels.any { it == TennisColors.Ball.toArgb() })
    }
}
