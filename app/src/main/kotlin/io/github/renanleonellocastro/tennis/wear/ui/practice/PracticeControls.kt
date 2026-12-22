package io.github.renanleonellocastro.tennis.wear.ui.practice

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import io.github.renanleonellocastro.tennis.core.app.PracticeActions
import io.github.renanleonellocastro.tennis.wear.R
import io.github.renanleonellocastro.tennis.wear.ui.common.SmallKey

/** The bottom of the practice: undo and the next block. */
@Composable
fun PracticeControls(practice: PracticeActions) {
    Column(Modifier.fillMaxSize().padding(bottom = 10.dp), verticalArrangement = Arrangement.Bottom, horizontalAlignment = Alignment.CenterHorizontally) {
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            SmallKey(stringResource(R.string.key_undo), practice::undo)
            SmallKey(stringResource(R.string.practice_next), practice::nextBlock, isPrimary = true)
        }
    }
}
