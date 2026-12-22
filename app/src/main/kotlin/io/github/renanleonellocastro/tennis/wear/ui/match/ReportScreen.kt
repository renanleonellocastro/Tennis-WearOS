package io.github.renanleonellocastro.tennis.wear.ui.match

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import io.github.renanleonellocastro.tennis.core.app.FinalActions
import io.github.renanleonellocastro.tennis.wear.ui.common.Labels
import io.github.renanleonellocastro.tennis.wear.ui.common.ScreenFrame
import io.github.renanleonellocastro.tennis.wear.ui.common.SmallKey
import io.github.renanleonellocastro.tennis.wear.ui.common.TennisList

private const val PREVIOUS = "‹"
private const val NEXT = "›"

/** One page of the statistics, with the keys that turn the pages. */
@Composable
fun ReportScreen(final: FinalActions, page: Int) {
    val shown = final.pages()[page]
    ScreenFrame(onBack = final::backToFinal) {
        TennisList(title = stringResource(Labels.reportTitle(shown.title))) {
            items(shown.rows.size) { index -> ReportLine(shown.rows[index]) }
            item { PageKeys({ final.turnPage(page, -1) }, { final.turnPage(page, 1) }) }
        }
    }
}

@Composable
private fun PageKeys(onPrevious: () -> Unit, onNext: () -> Unit) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally)) {
        SmallKey(PREVIOUS, onPrevious)
        SmallKey(NEXT, onNext, isPrimary = true)
    }
}
