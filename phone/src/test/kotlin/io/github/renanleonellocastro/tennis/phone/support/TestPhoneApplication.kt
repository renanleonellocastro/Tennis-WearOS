package io.github.renanleonellocastro.tennis.phone.support

import io.github.renanleonellocastro.tennis.phone.PhoneApplication
import io.github.renanleonellocastro.tennis.phone.save.HealthStore

/** The phone app with a fake Health Connect. */
class TestPhoneApplication : PhoneApplication() {
    val store = FakeHealthStore()

    override fun createHealthStore(): HealthStore = store
}
