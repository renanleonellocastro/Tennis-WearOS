package io.github.renanleonellocastro.tennis.wear.ui.match

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import io.github.renanleonellocastro.tennis.core.flow.Notice
import io.github.renanleonellocastro.tennis.wear.ui.common.Labels
import io.github.renanleonellocastro.tennis.wear.ui.common.TimedBanner

/** A notice over the score after a game, a set, a fault or an undo; the change of ends stays until the next entry. */
@Composable
fun NoticeBanner(notice: Notice?, serial: Int) {
    val text = notice?.let(Labels::notice) ?: return
    TimedBanner(stringResource(text), serial, notice.visibleMillis)
}
