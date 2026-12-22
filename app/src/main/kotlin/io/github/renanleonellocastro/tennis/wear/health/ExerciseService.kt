package io.github.renanleonellocastro.tennis.wear.health

import android.Manifest
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import androidx.annotation.RequiresApi
import io.github.renanleonellocastro.tennis.wear.R
import io.github.renanleonellocastro.tennis.wear.ui.MainActivity

/**
 * Keeps the app alive while a match or practice records, so heart rate
 * and GPS keep arriving with the screen off. Tapping its notice opens the match.
 */
class ExerciseService : Service() {
    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val usesGps = intent?.getBooleanExtra(USES_GPS, false) == true
        runCatching { startInForeground(usesGps) }.onFailure { stopSelf() }
        return START_NOT_STICKY
    }

    /** Before Android 14 a service needs no type to read sensors in the foreground. */
    private fun startInForeground(usesGps: Boolean) = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
        startForeground(NOTIFICATION_ID, notification(), foregroundTypes(usesGps))
    } else {
        startForeground(NOTIFICATION_ID, notification())
    }

    @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
    private fun foregroundTypes(usesGps: Boolean): Int {
        val gps = usesGps && isGranted(Manifest.permission.ACCESS_FINE_LOCATION)
        return ServiceInfo.FOREGROUND_SERVICE_TYPE_HEALTH or (if (gps) ServiceInfo.FOREGROUND_SERVICE_TYPE_LOCATION else 0)
    }

    private fun isGranted(permission: String) = checkSelfPermission(permission) == PackageManager.PERMISSION_GRANTED

    private fun notification(): Notification {
        val manager = getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(NotificationChannel(CHANNEL, getString(R.string.exercise_channel), NotificationManager.IMPORTANCE_LOW))
        val open = PendingIntent.getActivity(this, 0, Intent(this, MainActivity::class.java), PendingIntent.FLAG_IMMUTABLE)
        return Notification.Builder(this, CHANNEL).setSmallIcon(R.drawable.ic_launcher).setOngoing(true)
            .setContentTitle(getString(R.string.exercise_channel)).setContentText(getString(R.string.exercise_notification))
            .setContentIntent(open).build()
    }

    companion object {
        private const val CHANNEL = "exercise"
        private const val NOTIFICATION_ID = 1
        private const val USES_GPS = "uses_gps"

        /** Starts only with the body sensor permission, without which Android refuses a health service. */
        fun start(context: Context, usesGps: Boolean) {
            if (context.checkSelfPermission(Manifest.permission.BODY_SENSORS) != PackageManager.PERMISSION_GRANTED) return
            context.startForegroundService(Intent(context, ExerciseService::class.java).putExtra(USES_GPS, usesGps))
        }

        fun stop(context: Context) {
            val service = Intent(context, ExerciseService::class.java)
            context.stopService(service)
        }
    }
}
