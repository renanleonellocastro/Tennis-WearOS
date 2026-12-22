package io.github.renanleonellocastro.tennis.phone

import android.content.Intent
import android.net.Uri
import android.os.Looper
import android.widget.Button
import android.widget.TextView
import androidx.health.connect.client.records.DistanceRecord
import androidx.health.connect.client.records.ExerciseRouteResult
import androidx.health.connect.client.records.ExerciseSessionRecord
import androidx.health.connect.client.records.HeartRateRecord
import androidx.health.connect.client.records.StepsRecord
import androidx.health.connect.client.records.TotalCaloriesBurnedRecord
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.renanleonellocastro.tennis.core.workout.Workout
import io.github.renanleonellocastro.tennis.core.workout.WorkoutLink
import io.github.renanleonellocastro.tennis.phone.save.WorkoutPermissions
import io.github.renanleonellocastro.tennis.phone.support.SampleWorkouts
import io.github.renanleonellocastro.tennis.phone.support.TestPhoneApplication
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

/** The save screen with a fake Health Connect: what it shows and what it writes. */
@RunWith(AndroidJUnit4::class)
@Config(application = TestPhoneApplication::class)
class SaveWorkoutActivityTest {
    private val app: TestPhoneApplication = ApplicationProvider.getApplicationContext()
    private val store = app.store

    private fun open(workout: Workout?): ActivityScenario<SaveWorkoutActivity> {
        val intent = Intent(app, SaveWorkoutActivity::class.java)
        workout?.let { intent.action = Intent.ACTION_VIEW; intent.data = Uri.parse(WorkoutLink.of(it)) }
        return ActivityScenario.launch<SaveWorkoutActivity>(intent).also { shadowOf(Looper.getMainLooper()).idle() }
    }

    private fun shownText(scenario: ActivityScenario<SaveWorkoutActivity>): String {
        var text = ""
        scenario.onActivity { text = it.findViewById<TextView>(R.id.status).text.toString() }
        return text
    }

    @Test
    fun `opened from the launcher it says how to save a match`() {
        assertEquals(app.getString(R.string.status_how_to), shownText(open(null)))
        assertTrue(store.inserted.isEmpty())
    }

    @Test
    fun `without Health Connect it asks to install it`() {
        store.isReady = false
        assertEquals(app.getString(R.string.status_unavailable), shownText(open(SampleWorkouts.match)))
    }

    @Test
    fun `with every permission it saves the whole match`() {
        store.granted = WorkoutPermissions.ALL
        assertEquals(app.getString(R.string.status_saved), shownText(open(SampleWorkouts.match)))
        assertTrue(store.requests.isEmpty())
        val session = store.inserted.filterIsInstance<ExerciseSessionRecord>().single()
        assertEquals(ExerciseSessionRecord.EXERCISE_TYPE_TENNIS, session.exerciseType)
        assertEquals("Tennis match 6-4 6-3", session.title)
        assertEquals("Clay, Friendly", session.notes)
        assertEquals(2, session.laps.size)
        assertEquals(session.endTime, session.laps.last().endTime)
        assertEquals(4, store.inserted.size - 1)
    }

    @Test
    fun `the heart rate keeps only readings inside the match`() {
        store.granted = WorkoutPermissions.ALL
        open(SampleWorkouts.match)
        val heart = store.inserted.filterIsInstance<HeartRateRecord>().single()
        assertEquals(listOf(98L, 131L), heart.samples.map { it.beatsPerMinute })
        assertEquals(410.0, store.inserted.filterIsInstance<TotalCaloriesBurnedRecord>().single().energy.inKilocalories, 0.0)
        assertEquals(5200L, store.inserted.filterIsInstance<StepsRecord>().single().count)
        assertEquals(3100.0, store.inserted.filterIsInstance<DistanceRecord>().single().distance.inMeters, 0.0)
    }

    @Test
    fun `it asks for missing permissions and saves what the user allowed`() {
        store.grantedOnRequest = setOf(WorkoutPermissions.EXERCISE)
        assertEquals(app.getString(R.string.status_saved), shownText(open(SampleWorkouts.match)))
        assertEquals(listOf(WorkoutPermissions.ALL), store.requests)
        val session = store.inserted.single() as ExerciseSessionRecord
        assertTrue(session.exerciseRouteResult is ExerciseRouteResult.NoData)
    }

    @Test
    fun `without the exercise permission nothing is saved`() {
        store.grantedOnRequest = setOf(WorkoutPermissions.HEART_RATE)
        assertEquals(app.getString(R.string.status_denied), shownText(open(SampleWorkouts.match)))
        assertTrue(store.inserted.isEmpty())
    }

    @Test
    fun `a refusal of Health Connect is told`() {
        store.granted = WorkoutPermissions.ALL
        store.isRefusing = true
        assertEquals(app.getString(R.string.status_failed), shownText(open(SampleWorkouts.match)))
    }

    @Test
    fun `a practice with nothing measured is only the exercise and its blocks`() {
        store.granted = WorkoutPermissions.ALL
        open(SampleWorkouts.practice)
        val session = store.inserted.single() as ExerciseSessionRecord
        assertEquals("Tennis practice", session.title)
        assertNull(session.notes)
        assertEquals(2, session.laps.size)
    }

    @Test
    fun `close leaves the screen`() {
        val scenario = open(null)
        scenario.onActivity { it.findViewById<Button>(R.id.close).performClick() }
        scenario.onActivity { assertTrue(it.isFinishing) }
    }

    @Test
    @Config(qualifiers = "pt")
    fun `the exercise is named in the language of the phone`() {
        store.granted = WorkoutPermissions.ALL
        open(SampleWorkouts.match)
        val session = store.inserted.filterIsInstance<ExerciseSessionRecord>().single()
        assertEquals("Partida de tênis 6-4 6-3", session.title)
        assertEquals("Saibro, Amistoso", session.notes)
    }
}
