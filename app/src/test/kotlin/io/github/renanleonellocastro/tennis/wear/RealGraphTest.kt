package io.github.renanleonellocastro.tennis.wear

import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.renanleonellocastro.tennis.core.app.Screen
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

/** The real application builds the real graph; Health Services is only reached when a match starts. */
@RunWith(AndroidJUnit4::class)
@Config(application = TennisApplication::class)
class RealGraphTest {
    @Test
    fun `the application builds the watch graph on the home screen`() {
        val application = ApplicationProvider.getApplicationContext<TennisApplication>()
        assertEquals(Screen.Home, application.graph.flow.screen)
    }
}
