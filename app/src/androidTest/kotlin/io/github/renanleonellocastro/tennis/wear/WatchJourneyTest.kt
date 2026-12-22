package io.github.renanleonellocastro.tennis.wear

import android.Manifest
import android.content.Context
import android.graphics.Bitmap
import android.os.Build
import androidx.annotation.StringRes
import androidx.compose.ui.test.hasScrollToIndexAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.rule.GrantPermissionRule
import androidx.test.uiautomator.UiDevice
import io.github.renanleonellocastro.tennis.core.workout.WorkoutKind
import io.github.renanleonellocastro.tennis.core.workout.WorkoutLink
import io.github.renanleonellocastro.tennis.wear.storage.PreferencesSettings
import io.github.renanleonellocastro.tennis.wear.ui.MainActivity
import io.github.renanleonellocastro.tennis.wear.ui.match.COURT_TAG
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File

/**
 * End to end on a Wear OS emulator or watch, with the real Health Services:
 * a detailed match from setup to the share link, a practice and the about
 * screen. With the
 * instrumentation argument screenshots=true it also saves the screens for the
 * docs (see scripts/screenshots.sh).
 */
@RunWith(AndroidJUnit4::class)
class WatchJourneyTest {
    @get:Rule
    val permissions: GrantPermissionRule = GrantPermissionRule.grant(*runtimePermissions())

    @get:Rule
    val compose = createEmptyComposeRule()

    private val context: Context = ApplicationProvider.getApplicationContext()
    private val shouldSave = InstrumentationRegistry.getArguments().getString("screenshots") == "true"
    private val graph get() = (context as TennisApplication).graph

    @Before
    fun startClean() {
        // The app lives on between the tests of one run: each test starts on an empty home screen.
        context.getSharedPreferences("settings", Context.MODE_PRIVATE).edit().clear().commit()
        InstrumentationRegistry.getInstrumentation().runOnMainSync { graph.flow.state.closeSession() }
        ActivityScenario.launch(MainActivity::class.java)
    }

    private fun text(@StringRes id: Int) = context.getString(id)

    private fun tap(@StringRes id: Int) {
        compose.waitForIdle()
        if (compose.onAllNodes(hasScrollToIndexAction()).fetchSemanticsNodes().isNotEmpty()) {
            compose.onNode(hasScrollToIndexAction()).performScrollToNode(hasText(text(id)))
        }
        compose.onNode(hasText(text(id))).performClick()
    }

    private fun tapHalf(@StringRes id: Int) = compose.onNodeWithContentDescription(text(id)).performClick()

    private fun snap(name: String) {
        if (!shouldSave) return
        compose.waitForIdle()
        Thread.sleep(SETTLE_MILLIS)
        val folder = File(context.getExternalFilesDir(null), "screens").apply { mkdirs() }
        val shot = InstrumentationRegistry.getInstrumentation().uiAutomation.takeScreenshot()
        File(folder, "$name.png").outputStream().use { shot.compress(Bitmap.CompressFormat.PNG, 100, it) }
    }

    @Test
    fun aDetailedMatchFromSetupToTheShareLink() {
        snap("01-home")
        tap(R.string.home_start_match)
        tap(R.string.setup_detail)
        tap(R.string.setup_format)
        tap(R.string.setup_format)
        snap("02-setup")
        tap(R.string.setup_start)
        playDetailedGames()
        endPauseWithTap()
        tap(R.string.key_more)
        snap("06-match-menu")
        tap(R.string.match_menu_end)
        tap(R.string.value_yes)
        snap("07-final")
        tap(R.string.final_report)
        snap("08-report")
        compose.onNode(hasText("›")).performClick()
        snap("09-report-serve")
        repeat(REPORT_PAGES - 1) { compose.onNode(hasText("›")).performClick() }
        UiDevice.getInstance(InstrumentationRegistry.getInstrumentation()).pressBack()
        tap(R.string.final_save)
        tap(R.string.tag_surface)
        tap(R.string.tag_kind)
        snap("10-tags")
        tap(R.string.final_save)
        showsText(text(R.string.message_saved))
        snap("11-share")
        tap(R.string.share_health_connect)
        compose.onNode(hasText(text(R.string.share_sent))).assertExists()
        tap(R.string.share_show_code)
        snap("12-code")
        assertTrue(PreferencesSettings(context).lastLink!!.startsWith("https://renanleonellocastro.github.io/Tennis/#r="))
        assertSavedWorkout()
    }

    /** The workout of the match, with its score and one lap per set, waits for the phone. */
    private fun assertSavedWorkout() {
        val workout = WorkoutLink.parse(PreferencesSettings(context).lastWorkout)!!
        assertEquals(WorkoutKind.MATCH, workout.kind)
        assertTrue(workout.laps.isNotEmpty())
    }

    private fun playDetailedGames() {
        repeat(3) { winPointWith(R.string.label_me, R.string.ending_winner) }
        snap("03-match")
        compose.onNodeWithTag(COURT_TAG).assertExists()
        tapHalf(R.string.label_opponent)
        snap("04-ending")
        compose.onNode(hasText(text(R.string.ending_out))).assert(hasText(text(R.string.player_me)))
        tap(R.string.ending_out)
        showsText(text(R.string.ending_out) + " " + text(R.string.player_me))
        snap("05-out-side")
        tap(R.string.out_wide_left)
        winPointWith(R.string.label_me, R.string.ending_ace)
        tap(R.string.key_fault)
        showsText(SECOND_SERVE_MARK)
        tap(R.string.key_fault)
    }

    /** While paused, a tap on the score only ends the pause. */
    private fun endPauseWithTap() {
        tap(R.string.key_more)
        tap(R.string.match_menu_pause)
        val entries = graph.flow.match!!.session.engine.entries.size
        tapHalf(R.string.label_me)
        compose.waitForIdle()
        assertFalse(graph.flow.match!!.play.isPaused)
        assertEquals(entries, graph.flow.match!!.session.engine.entries.size)
    }

    private fun showsText(value: String) {
        compose.waitForIdle()
        compose.onNode(hasText(value)).assertExists()
    }

    private fun winPointWith(@StringRes player: Int, @StringRes ending: Int) {
        tapHalf(player)
        tap(ending)
    }

    @Test
    fun aPracticeWithTwoBlocks() {
        tap(R.string.home_practice)
        repeat(4) { tapHalf(R.string.practice_hit) }
        tapHalf(R.string.practice_miss)
        showsText(PRACTICE_RATE)
        snap("13-practice")
        tap(R.string.practice_next)
        tapHalf(R.string.practice_hit)
        tap(R.string.key_more)
        tap(R.string.practice_menu_end)
        snap("14-practice-summary")
        tap(R.string.final_save)
        assertTrue(graph.flow.practice == null)
    }

    @Test
    fun theAboutScreenShowsTheVersion() {
        tap(R.string.home_about)
        showsText(text(R.string.app_name) + " " + BuildConfig.VERSION_NAME)
    }

    /** Wear OS 3 (API 30) has no notification permission; granting it there fails. */
    private fun runtimePermissions(): Array<String> {
        val body = listOf(Manifest.permission.BODY_SENSORS, Manifest.permission.ACTIVITY_RECOGNITION, Manifest.permission.ACCESS_FINE_LOCATION)
        val notifications = listOf(Manifest.permission.POST_NOTIFICATIONS).filter { Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU }
        return (body + notifications).toTypedArray()
    }

    private companion object {
        const val SETTLE_MILLIS = 1200L
        const val REPORT_PAGES = 6
        const val SECOND_SERVE_MARK = "2"
        const val PRACTICE_RATE = "80%"
    }
}
