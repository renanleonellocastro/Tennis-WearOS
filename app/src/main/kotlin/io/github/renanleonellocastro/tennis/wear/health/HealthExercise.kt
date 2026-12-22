package io.github.renanleonellocastro.tennis.wear.health

import android.content.Context
import android.util.Log
import androidx.health.services.client.ExerciseClient
import androidx.health.services.client.HealthServices
import androidx.health.services.client.data.ExerciseConfig
import androidx.health.services.client.data.ExerciseType
import androidx.health.services.client.clearUpdateCallback
import androidx.health.services.client.endExercise
import androidx.health.services.client.getCapabilities
import androidx.health.services.client.pauseExercise
import androidx.health.services.client.resumeExercise
import androidx.health.services.client.startExercise
import io.github.renanleonellocastro.tennis.core.app.ExercisePort
import io.github.renanleonellocastro.tennis.core.session.ExerciseReading
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

/**
 * A tennis exercise in Health Services. When the watch refuses (no
 * permission, no sensor), the match goes on without body data.
 */
class HealthExercise(private val context: Context, onReading: (ExerciseReading) -> Unit) : ExercisePort {
    private val client: ExerciseClient by lazy { HealthServices.getClient(context).exerciseClient }
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    private val callback = ExerciseReadings(onReading)

    override fun start(usesGps: Boolean) = safely {
        val supported = client.getCapabilities().getExerciseTypeCapabilities(ExerciseType.TENNIS).supportedDataTypes
        client.setUpdateCallback(callback)
        client.startExercise(configOf(supported.intersect(ExerciseReadings.dataTypes(usesGps)), usesGps))
        ExerciseService.start(context, usesGps)
    }

    override fun pause() = safely { client.pauseExercise() }

    override fun resume() = safely { client.resumeExercise() }

    override fun end() = safely {
        ExerciseService.stop(context)
        client.endExercise()
        client.clearUpdateCallback(callback)
    }

    private fun configOf(dataTypes: Set<androidx.health.services.client.data.DataType<*, *>>, usesGps: Boolean) =
        ExerciseConfig.builder(ExerciseType.TENNIS).setDataTypes(dataTypes)
            .setIsAutoPauseAndResumeEnabled(false).setIsGpsEnabled(usesGps).build()

    private fun safely(action: suspend () -> Unit) {
        scope.launch {
            runCatching { action() }.onFailure { Log.w(TAG, "Health Services refused the request", it) }
        }
    }

    private companion object {
        const val TAG = "HealthExercise"
    }
}
