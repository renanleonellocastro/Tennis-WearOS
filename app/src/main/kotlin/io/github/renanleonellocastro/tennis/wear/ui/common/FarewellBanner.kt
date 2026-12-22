package io.github.renanleonellocastro.tennis.wear.ui.common

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import io.github.renanleonellocastro.tennis.core.app.Farewell

/** Saved! or Discarded, for a moment over the screen that follows a session. */
@Composable
fun FarewellBanner(farewell: Farewell?) {
    farewell?.let { TimedBanner(stringResource(Labels.farewell(it)), it, Farewell.VISIBLE_MILLIS) }
}
