package io.github.renanleonellocastro.tennis.wear

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import io.github.renanleonellocastro.tennis.core.app.AppPorts
import io.github.renanleonellocastro.tennis.core.app.ExercisePort
import io.github.renanleonellocastro.tennis.core.app.PhonePort
import io.github.renanleonellocastro.tennis.core.app.TennisFlow
import io.github.renanleonellocastro.tennis.core.session.ExerciseReading
import io.github.renanleonellocastro.tennis.core.session.SessionFactory
import io.github.renanleonellocastro.tennis.core.session.TimeSource
import io.github.renanleonellocastro.tennis.wear.device.PackageGps
import io.github.renanleonellocastro.tennis.wear.device.RemotePhone
import io.github.renanleonellocastro.tennis.wear.device.SystemTime
import io.github.renanleonellocastro.tennis.wear.device.VibratorHaptics
import io.github.renanleonellocastro.tennis.wear.health.HealthExercise
import io.github.renanleonellocastro.tennis.wear.storage.PreferencesMatchStore
import io.github.renanleonellocastro.tennis.wear.storage.PreferencesSettings
import java.util.Locale

/**
 * Wires the core to the watch. Each change of the flow bumps [version],
 * which is what makes the Compose screens draw again.
 */
class AppGraph(context: Context, exercise: (AppGraph) -> ExercisePort, phone: PhonePort, time: TimeSource) {
    var version by mutableIntStateOf(0)
        private set
    private val store = PreferencesMatchStore(context)
    private val ports = AppPorts(
        exercise(this), VibratorHaptics(context), phone, PreferencesSettings(context), store,
        SessionFactory(time, store), Locale.getDefault().language, PackageGps(context), BuildConfig.VERSION_NAME,
    )
    val flow = TennisFlow(ports) { version++ }

    fun onReading(reading: ExerciseReading) = flow.onReading(reading)

    companion object {
        fun forWatch(context: Context): AppGraph =
            AppGraph(context, { graph -> HealthExercise(context, graph::onReading) }, RemotePhone(context), SystemTime())
    }
}
