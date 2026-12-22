package io.github.renanleonellocastro.tennis.phone

import android.widget.Button
import android.widget.TextView
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.renanleonellocastro.tennis.phone.health.HealthConnectStore
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

/** The privacy policy that Health Connect opens, and the real store of the app. */
@RunWith(AndroidJUnit4::class)
@Config(application = PhoneApplication::class)
class PrivacyActivityTest {
    @Test
    fun `the policy says the app only writes and closes`() {
        val scenario = ActivityScenario.launch(PrivacyActivity::class.java)
        scenario.onActivity {
            assertTrue(it.findViewById<TextView>(R.id.privacy).text.contains("never reads"))
            it.findViewById<Button>(R.id.close).performClick()
            assertTrue(it.isFinishing)
        }
    }

    @Test
    fun `the app saves in the real Health Connect`() {
        val app = ApplicationProvider.getApplicationContext<PhoneApplication>()
        assertTrue(app.healthStore is HealthConnectStore)
    }
}
