package io.github.renanleonellocastro.tennis.wear.ui.share

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import io.github.renanleonellocastro.tennis.core.app.ShareActions
import io.github.renanleonellocastro.tennis.wear.R
import io.github.renanleonellocastro.tennis.wear.ui.common.ChipList
import io.github.renanleonellocastro.tennis.wear.ui.common.ChipRow
import io.github.renanleonellocastro.tennis.wear.ui.common.ScreenFrame

/**
 * The report link: open it on the paired phone, save the workout in Health
 * Connect through the Tennis phone app, or show the link as a code another
 * phone can scan.
 */
@Composable
fun ShareScreen(share: ShareActions, link: String) {
    var isSent by remember(link) { mutableStateOf(false) }
    val workoutRow = share.workout?.let { ChipRow(R.string.share_health_connect, { share.saveWorkout(it).also { isSent = true } }) }
    val rows = listOfNotNull(
        ChipRow(R.string.share_open_on_phone, { share.openOnPhone(link).also { isSent = true } }, isPrimary = true),
        workoutRow,
        ChipRow(R.string.share_show_code, { share.showCode(link) }),
        ChipRow(R.string.share_done, share::done),
    )
    val lines = if (isSent) listOf(stringResource(R.string.share_sent)) else emptyList()
    ScreenFrame(onBack = share::done) { ChipList(rows, stringResource(R.string.share_title), lines) }
}
