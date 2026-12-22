package io.github.renanleonellocastro.tennis.phone

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.TextView
import androidx.health.connect.client.HealthConnectClient
import androidx.health.connect.client.records.DistanceRecord
import androidx.health.connect.client.records.ExerciseRouteResult
import androidx.health.connect.client.records.ExerciseSessionRecord
import androidx.health.connect.client.records.HeartRateRecord
import androidx.health.connect.client.records.Record
import androidx.health.connect.client.records.StepsRecord
import androidx.health.connect.client.records.TotalCaloriesBurnedRecord
import androidx.health.connect.client.request.ReadRecordsRequest
import androidx.health.connect.client.time.TimeRangeFilter
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.renanleonellocastro.tennis.core.model.MatchKind
import io.github.renanleonellocastro.tennis.core.model.MatchTags
import io.github.renanleonellocastro.tennis.core.model.Surface
import io.github.renanleonellocastro.tennis.core.share.ActivityTotals
import io.github.renanleonellocastro.tennis.core.share.GpsSample
import io.github.renanleonellocastro.tennis.core.share.HeartSample
import io.github.renanleonellocastro.tennis.core.workout.Lap
import io.github.renanleonellocastro.tennis.core.workout.Workout
import io.github.renanleonellocastro.tennis.core.workout.WorkoutKind
import io.github.renanleonellocastro.tennis.core.workout.WorkoutLink
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.time.Instant
import kotlin.reflect.KClass

/**
 * The link from the watch opened on a phone with the real Health Connect:
 * the match is written and read back. Needs Android 14 or newer, where
 * Health Connect is part of the system.
 */
@RunWith(AndroidJUnit4::class)
class HealthConnectJourneyTest {
    private val context: Context = ApplicationProvider.getApplicationContext()
    private val client by lazy { HealthConnectClient.getOrCreate(context) }
    private val start = Instant.now().minusSeconds(DAY).epochSecond
    private val workout = Workout(
        WorkoutKind.MATCH, start, ActivityTotals(1800, 1750, 240, 2100, 1400), "6-3 6-2",
        MatchTags(Surface.HARD, MatchKind.MATCH),
        List(30) { HeartSample(it * 60, 100 + it) },
        List(20) { GpsSample(it * 5, -23.5505 + it * 0.00001, -46.6333) },
        listOf(Lap(0, 900), Lap(900, 1800)),
    )

    @Before
    fun grantHealthPermissions() = PERMISSIONS.forEach { permission ->
        InstrumentationRegistry.getInstrumentation().uiAutomation
            .executeShellCommand("pm grant ${context.packageName} android.permission.health.$permission").close()
    }

    @After
    fun deleteTheMatch() = runBlocking {
        RECORD_TYPES.forEach { client.deleteRecords(it, TimeRangeFilter.between(window().first, window().second)) }
    }

    @Test
    fun theMatchFromTheWatchIsSavedInHealthConnect() {
        open(WorkoutLink.of(workout))
        val session = read(ExerciseSessionRecord::class).single()
        assertEquals(ExerciseSessionRecord.EXERCISE_TYPE_TENNIS, session.exerciseType)
        assertEquals(context.getString(R.string.title_match, "6-3 6-2"), session.title)
        assertEquals(2, session.laps.size)
        assertEquals(20, (session.exerciseRouteResult as ExerciseRouteResult.Data).exerciseRoute.route.size)
        assertEquals(30, read(HeartRateRecord::class).single().samples.size)
        assertEquals(2100L, read(StepsRecord::class).single().count)
    }

    @Test
    fun savingTheSameMatchAgainKeepsOneCopy() {
        repeat(2) { open(WorkoutLink.of(workout)) }
        assertEquals(1, read(ExerciseSessionRecord::class).size)
    }

    private fun open(link: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(link)).setClass(context, SaveWorkoutActivity::class.java)
        ActivityScenario.launch<SaveWorkoutActivity>(intent).use { scenario -> waitUntilSaved(scenario) }
    }

    private fun waitUntilSaved(scenario: ActivityScenario<SaveWorkoutActivity>) {
        val saved = context.getString(R.string.status_saved)
        var shown = ""
        repeat(ATTEMPTS) {
            scenario.onActivity { shown = it.findViewById<TextView>(R.id.status).text.toString() }
            if (shown == saved) return
            Thread.sleep(WAIT_MILLIS)
        }
        assertEquals(saved, shown)
    }

    private fun <T : Record> read(type: KClass<T>): List<T> = runBlocking {
        client.readRecords(ReadRecordsRequest(type, TimeRangeFilter.between(window().first, window().second))).records
            .filter { it.metadata.dataOrigin.packageName == context.packageName }
    }

    private fun window(): Pair<Instant, Instant> = Instant.ofEpochSecond(start) to Instant.ofEpochSecond(start + DAY / 2)

    private companion object {
        const val DAY = 86_400L
        const val ATTEMPTS = 50
        const val WAIT_MILLIS = 200L
        val PERMISSIONS = listOf(
            "WRITE_EXERCISE", "WRITE_EXERCISE_ROUTE", "WRITE_HEART_RATE", "WRITE_TOTAL_CALORIES_BURNED",
            "WRITE_STEPS", "WRITE_DISTANCE", "READ_EXERCISE", "READ_EXERCISE_ROUTES", "READ_HEART_RATE",
            "READ_TOTAL_CALORIES_BURNED", "READ_STEPS", "READ_DISTANCE",
        )
        val RECORD_TYPES = listOf(
            ExerciseSessionRecord::class, HeartRateRecord::class, TotalCaloriesBurnedRecord::class,
            StepsRecord::class, DistanceRecord::class,
        )
    }
}
