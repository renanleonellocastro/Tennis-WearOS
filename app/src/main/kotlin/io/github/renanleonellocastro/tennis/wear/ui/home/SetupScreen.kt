package io.github.renanleonellocastro.tennis.wear.ui.home

import androidx.compose.runtime.Composable
import io.github.renanleonellocastro.tennis.core.app.SetupActions
import io.github.renanleonellocastro.tennis.wear.R
import io.github.renanleonellocastro.tennis.wear.ui.common.ChipList
import io.github.renanleonellocastro.tennis.wear.ui.common.ChipRow
import io.github.renanleonellocastro.tennis.wear.ui.common.Labels
import io.github.renanleonellocastro.tennis.wear.ui.common.ScreenFrame

/** The match setup: each row moves to its next option when tapped. A watch without GPS has no GPS row. */
@Composable
fun SetupScreen(actions: SetupActions) {
    ScreenFrame(onBack = actions::back) { ChipList(setupRows(actions)) }
}

private fun setupRows(actions: SetupActions): List<ChipRow> {
    val setup = actions.setup
    return listOfNotNull(
        ChipRow(R.string.setup_start, actions::start, isPrimary = true),
        ChipRow(R.string.setup_format, actions::nextFormat, Labels.format(setup.format)),
        ChipRow(R.string.setup_advantage, actions::toggleAdvantage, Labels.yesNo(!setup.isNoAdvantage)),
        ChipRow(R.string.setup_detail, actions::toggleDetail, if (setup.isDetailed) R.string.detail_detailed else R.string.detail_simple),
        ChipRow(R.string.setup_first_serve, actions::toggleFirstServer, Labels.player(setup.firstServer)),
        ChipRow(R.string.setup_gps, actions::toggleGps, Labels.yesNo(setup.usesGps)).takeIf { actions.hasGps },
    )
}
