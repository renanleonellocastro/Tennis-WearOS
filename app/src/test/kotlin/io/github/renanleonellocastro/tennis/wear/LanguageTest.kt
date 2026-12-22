package io.github.renanleonellocastro.tennis.wear

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.renanleonellocastro.tennis.wear.support.TestTennisApplication
import io.github.renanleonellocastro.tennis.wear.support.WatchRule
import io.github.renanleonellocastro.tennis.wear.ui.MainActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

/** The screens follow the language of the watch. */
@RunWith(AndroidJUnit4::class)
@Config(application = TestTennisApplication::class, qualifiers = "pt-rBR-w192dp-h192dp-round-watch")
class LanguageTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()
    private val watch by lazy { WatchRule(compose) }

    @Test
    fun `a watch in Portuguese shows Portuguese`() {
        watch.tap("Iniciar partida")
        watch.shows("Formato")
        watch.tap("Iniciar")
        watch.shows("FALTA")
    }
}
