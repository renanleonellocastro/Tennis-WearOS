package io.github.renanleonellocastro.tennis.phone

import android.app.Application
import io.github.renanleonellocastro.tennis.phone.health.HealthConnectStore
import io.github.renanleonellocastro.tennis.phone.save.HealthStore

/** Holds the health store for the whole process. */
open class PhoneApplication : Application() {
    val healthStore: HealthStore by lazy { createHealthStore() }

    /** The real Health Connect of the phone. Tests replace it. */
    protected open fun createHealthStore(): HealthStore = HealthConnectStore(this)
}
