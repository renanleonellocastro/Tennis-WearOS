package io.github.renanleonellocastro.tennis.wear.ui.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import io.github.renanleonellocastro.tennis.core.app.HomeActions
import io.github.renanleonellocastro.tennis.wear.R
import io.github.renanleonellocastro.tennis.wear.ui.common.ChipList
import io.github.renanleonellocastro.tennis.wear.ui.common.ScreenFrame

/** The name of the app and its version, such as Tennis 1.0.0. Back goes home. */
@Composable
fun AboutScreen(home: HomeActions) {
    ScreenFrame(onBack = home::backHome) {
        ChipList(emptyList(), title = stringResource(R.string.home_about), lines = listOf(stringResource(R.string.app_name) + " " + home.version))
    }
}
