package io.github.renanleonellocastro.tennis.phone.save

import io.github.renanleonellocastro.tennis.core.workout.Workout
import io.github.renanleonellocastro.tennis.core.workout.WorkoutLink

/**
 * Saves the workout of a link from the watch: checks that Health Connect is
 * there, asks once for the permissions still missing, then writes what the
 * user allowed. Only the exercise itself is needed to save.
 */
class SaveFlow(private val store: HealthStore, private val screen: SaveScreen, private val recordsOf: (Workout) -> WorkoutRecords) {
    private var pending: Workout? = null

    suspend fun start(link: String?) {
        pending = WorkoutLink.parse(link)
        when {
            pending == null -> screen.show(SaveStatus.HOW_TO)
            !store.isAvailable -> screen.show(SaveStatus.UNAVAILABLE)
            else -> proceed(store.grantedPermissions(), mayAsk = true)
        }
    }

    suspend fun onPermissions(granted: Set<String>) = proceed(granted, mayAsk = false)

    private suspend fun proceed(granted: Set<String>, mayAsk: Boolean) {
        when {
            mayAsk && !granted.containsAll(WorkoutPermissions.ALL) -> screen.askPermissions(WorkoutPermissions.ALL)
            WorkoutPermissions.EXERCISE in granted -> pending?.let { save(it, granted) }
            else -> screen.show(SaveStatus.DENIED)
        }
    }

    private suspend fun save(workout: Workout, granted: Set<String>) {
        screen.show(SaveStatus.SAVING)
        val isSaved = runCatching { store.insert(recordsOf(workout).allowedBy(granted)) }.isSuccess
        screen.show(if (isSaved) SaveStatus.SAVED else SaveStatus.FAILED)
    }
}
