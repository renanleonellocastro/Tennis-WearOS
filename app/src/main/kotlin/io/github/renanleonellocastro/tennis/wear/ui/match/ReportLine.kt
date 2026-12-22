package io.github.renanleonellocastro.tennis.wear.ui.match

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.Text
import io.github.renanleonellocastro.tennis.core.report.ReportRow
import io.github.renanleonellocastro.tennis.wear.ui.common.Labels
import io.github.renanleonellocastro.tennis.wear.ui.common.TennisColors

/** A row of the statistics: my value, the label, the opponent's value. */
@Composable
fun ReportLine(row: ReportRow) {
    val label = stringResource(Labels.reportLabel(row.label)) + (row.number?.let { " $it" }.orEmpty())
    Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp)) {
        Text(row.mine, Modifier.weight(1f), color = TennisColors.Ball, fontSize = 14.sp, textAlign = TextAlign.Start)
        Text(label, Modifier.weight(2f), color = TennisColors.Muted, fontSize = 12.sp, textAlign = TextAlign.Center)
        Text(row.opponents, Modifier.weight(1f), color = TennisColors.Text, fontSize = 14.sp, textAlign = TextAlign.End)
    }
}
