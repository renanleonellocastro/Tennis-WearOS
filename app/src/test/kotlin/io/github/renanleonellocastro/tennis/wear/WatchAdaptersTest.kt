package io.github.renanleonellocastro.tennis.wear

import android.content.Context
import android.os.SystemClock
import android.view.KeyEvent
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.renanleonellocastro.tennis.core.app.Screen
import io.github.renanleonellocastro.tennis.core.flow.Notice
import io.github.renanleonellocastro.tennis.core.model.MatchFormat
import io.github.renanleonellocastro.tennis.core.model.MatchKind
import io.github.renanleonellocastro.tennis.core.model.MatchSetup
import io.github.renanleonellocastro.tennis.core.model.MatchTags
import io.github.renanleonellocastro.tennis.core.model.Player
import io.github.renanleonellocastro.tennis.core.model.Surface
import io.github.renanleonellocastro.tennis.core.session.ExerciseReading
import io.github.renanleonellocastro.tennis.wear.device.RemotePhone
import io.github.renanleonellocastro.tennis.wear.device.SystemTime
import io.github.renanleonellocastro.tennis.wear.device.VibratorHaptics
import io.github.renanleonellocastro.tennis.wear.storage.PreferencesSettings
import io.github.renanleonellocastro.tennis.wear.support.TestTennisApplication
import io.github.renanleonellocastro.tennis.wear.support.WatchRule
import io.github.renanleonellocastro.tennis.wear.ui.MainActivity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

/** The adapters to the watch: storage, keys, clock, vibration, the phone and the language. */
@RunWith(AndroidJUnit4::class)
@Config(application = TestTennisApplication::class, qualifiers = "w192dp-h192dp-round-watch")
class WatchAdaptersTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()
    private val watch by lazy { WatchRule(compose) }
    private val context: Context get() = ApplicationProvider.getApplicationContext()

    private fun press(keyCode: Int) = compose.runOnUiThread {
        watch.activity.dispatchKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, keyCode))
    }

    @Test
    fun `the extra buttons log a fault, undo and close a practice block`() {
        press(KeyEvent.KEYCODE_STEM_1)
        watch.tap("Start match")
        watch.tap("Start")
        press(KeyEvent.KEYCODE_STEM_1)
        assertTrue(watch.app.graph.flow.match!!.play.scoreboard.isSecondServe)
        press(KeyEvent.KEYCODE_STEM_2)
        press(KeyEvent.KEYCODE_STEM_3)
        assertFalse(watch.app.graph.flow.match!!.play.scoreboard.isSecondServe)
        watch.tap("MORE")
        watch.tap("End match")
        watch.tap("Yes")
        watch.tap("Discard")
        watch.tap("Yes")
        watch.tap("Practice")
        watch.tapHalf("HIT")
        press(KeyEvent.KEYCODE_STEM_1)
        watch.shows("Block 2")
        press(KeyEvent.KEYCODE_STEM_2)
    }

    private fun storeMatchWithOnePoint() {
        val other = AppGraph(context, { watch.app.exercise }, {}, watch.app.time)
        other.flow.home.openSetup()
        other.flow.setup.start()
        other.flow.match!!.play.pointFor(Player.ME)
        compose.activityRule.scenario.recreate()
    }

    @Test
    fun `a match left open is offered again, to resume or to discard`() {
        storeMatchWithOnePoint()
        watch.tap("Resume match")
        assertEquals(1, watch.app.graph.flow.match!!.session.engine.entries.size)
        watch.tap("MORE")
        watch.tap("End match")
        watch.tap("Yes")
        watch.tap("Discard")
        watch.tap("Yes")
        storeMatchWithOnePoint()
        watch.tap("Discard match")
        watch.tap("No")
        watch.tap("Discard match")
        watch.tap("Yes")
        compose.onNodeWithText("Discarded").assertExists()
        compose.onNodeWithText("Resume match").assertDoesNotExist()
    }

    @Test
    fun `the heart rate shows next to the clock`() {
        watch.tap("Start match")
        watch.tap("Start")
        watch.app.graph.onReading(ExerciseReading(heartRate = 140))
        watch.app.time.advanceSeconds(65)
        compose.mainClock.advanceTimeBy(2_000)
        watch.shows("1:05 ♥140")
    }

    @Test
    fun `settings keep the last setup, tags and link`() {
        val settings = PreferencesSettings(context)
        assertEquals(MatchSetup(), settings.setup)
        assertNull(settings.lastLink)
        val setup = MatchSetup(MatchFormat.PRO_SET, isNoAdvantage = true, isDetailed = true, firstServer = Player.OPPONENT, usesGps = true)
        settings.setup = setup
        settings.tags = MatchTags(Surface.GRASS, MatchKind.FRIENDLY)
        settings.lastLink = "link"
        val reread = PreferencesSettings(context)
        assertEquals(setup, reread.setup)
        assertEquals(MatchTags(Surface.GRASS, MatchKind.FRIENDLY), reread.tags)
        assertEquals("link", reread.lastLink)
    }

    @Test
    fun `each notice has its vibration`() {
        val haptics = VibratorHaptics(context)
        Notice.entries.forEach(haptics::buzz)
        assertTrue(shadowOf(context.getSystemService(android.os.Vibrator::class.java)).isVibrating)
    }

    @Test
    fun `the clock, the phone and the real graph`() {
        SystemClock.setCurrentTimeMillis(5_000)
        assertEquals(SystemClock.elapsedRealtime(), SystemTime().monotonicMillis())
        assertTrue(SystemTime().epochSeconds() > 0)
        RemotePhone(context).open("https://example.org")
        assertEquals(Screen.Home, AppGraph.forWatch(context).flow.screen)
    }

    @Test
    fun `back on the home screen leaves the app`() {
        watch.back()
        assertTrue(watch.activity.isFinishing)
    }
}
