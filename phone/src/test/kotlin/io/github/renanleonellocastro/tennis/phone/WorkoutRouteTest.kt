package io.github.renanleonellocastro.tennis.phone

import android.content.Context
import androidx.health.connect.client.records.ExerciseRouteResult
import androidx.health.connect.client.records.ExerciseSessionRecord
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.renanleonellocastro.tennis.core.model.MatchTags
import io.github.renanleonellocastro.tennis.core.model.Surface
import io.github.renanleonellocastro.tennis.core.workout.Workout
import io.github.renanleonellocastro.tennis.phone.save.WorkoutPermissions
import io.github.renanleonellocastro.tennis.phone.save.WorkoutRecords
import io.github.renanleonellocastro.tennis.phone.save.WorkoutTexts
import io.github.renanleonellocastro.tennis.phone.support.SampleWorkouts
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.time.ZoneId

/** The route and the tags of the exercise record. */
@RunWith(AndroidJUnit4::class)
class WorkoutRouteTest {
    private val texts = WorkoutTexts(ApplicationProvider.getApplicationContext<Context>().resources)

    private fun session(workout: Workout, granted: Set<String>) =
        WorkoutRecords(workout, texts, ZoneId.of("America/Sao_Paulo")).allowedBy(granted).first() as ExerciseSessionRecord

    @Test
    fun `the route keeps the positions inside the match`() {
        val route = session(SampleWorkouts.match, WorkoutPermissions.ALL).exerciseRouteResult as ExerciseRouteResult.Data
        assertEquals(listOf(-23.5505, -23.55051), route.exerciseRoute.route.map { it.latitude })
    }

    @Test
    fun `a match without positions has no route and the surface alone is a note`() {
        val workout = SampleWorkouts.match.copy(route = emptyList(), tags = MatchTags(Surface.GRASS))
        val session = session(workout, WorkoutPermissions.ALL)
        assertTrue(session.exerciseRouteResult is ExerciseRouteResult.NoData)
        assertEquals("Grass", session.notes)
    }

    @Test
    fun `the hard court tag is named`() {
        val workout = SampleWorkouts.match.copy(tags = MatchTags(Surface.HARD))
        assertEquals("Hard court", session(workout, WorkoutPermissions.ALL).notes)
    }
}
