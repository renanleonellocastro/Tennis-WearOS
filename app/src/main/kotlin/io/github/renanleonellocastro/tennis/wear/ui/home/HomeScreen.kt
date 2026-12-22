package io.github.renanleonellocastro.tennis.wear.ui.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import io.github.renanleonellocastro.tennis.core.app.HomeActions
import io.github.renanleonellocastro.tennis.wear.R
import io.github.renanleonellocastro.tennis.wear.ui.common.ChipList
import io.github.renanleonellocastro.tennis.wear.ui.common.ChipRow
import io.github.renanleonellocastro.tennis.wear.ui.common.ScreenFrame

/** The first screen: a new match, a practice, the match left open, the last report and about. */
@Composable
fun HomeScreen(home: HomeActions, onExit: () -> Unit) {
    ScreenFrame(onBack = onExit) { ChipList(homeRows(home), title = stringResource(R.string.app_name)) }
}

private fun homeRows(home: HomeActions): List<ChipRow> {
    val hasStoredMatch = home.hasStoredMatch
    return listOfNotNull(
        ChipRow(R.string.home_resume_match, home::resumeMatch, isPrimary = true).takeIf { hasStoredMatch },
        ChipRow(R.string.home_start_match, home::openSetup, isPrimary = !hasStoredMatch),
        ChipRow(R.string.home_practice, home::startPractice),
        ChipRow(R.string.home_discard_match, home::askDiscardStoredMatch).takeIf { hasStoredMatch },
        ChipRow(R.string.home_last_report, home::openLastReport).takeIf { home.lastLink != null },
        ChipRow(R.string.home_about, home::openAbout),
    )
}
