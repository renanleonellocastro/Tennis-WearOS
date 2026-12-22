package io.github.renanleonellocastro.tennis.wear.support

import android.content.pm.PackageManager
import io.github.renanleonellocastro.tennis.wear.AppGraph
import io.github.renanleonellocastro.tennis.wear.TennisApplication
import org.robolectric.Shadows.shadowOf

/** The app with fake Health Services, phone and clock on a watch with GPS; storage and vibration are the real Android ones. */
class TestTennisApplication : TennisApplication() {
    val exercise = FakeExercise()
    val opened = mutableListOf<String>()
    val time = ManualTime()

    fun setGps(hasGps: Boolean) = shadowOf(packageManager).setSystemFeature(PackageManager.FEATURE_LOCATION_GPS, hasGps)

    override fun createGraph(): AppGraph {
        setGps(true)
        return AppGraph(this, { exercise }, { opened += it }, time)
    }
}
