package io.github.renanleonellocastro.tennis.wear.device

import android.content.Context
import android.content.pm.PackageManager
import io.github.renanleonellocastro.tennis.core.app.GpsPresence

/** Asks the system whether the watch has a GPS. */
class PackageGps(private val context: Context) : GpsPresence {
    override fun hasGps(): Boolean = context.packageManager.hasSystemFeature(PackageManager.FEATURE_LOCATION_GPS)
}
