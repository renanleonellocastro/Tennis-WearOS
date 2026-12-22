package io.github.renanleonellocastro.tennis.wear.ui.match

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.Text
import io.github.renanleonellocastro.tennis.core.flow.Notice
import io.github.renanleonellocastro.tennis.wear.ui.common.Labels
import io.github.renanleonellocastro.tennis.wear.ui.common.TennisColors
import kotlinx.coroutines.delay

private const val SHOW_MILLIS = 1500L

/** A short notice over the score after a game, a set, a fault or an undo. */
@Composable
fun NoticeBanner(notice: Notice?, serial: Int) {
    val text = notice?.let(Labels::notice) ?: return
    var isVisible by remember(serial) { mutableStateOf(true) }
    LaunchedEffect(serial) {
        delay(SHOW_MILLIS)
        isVisible = false
    }
    if (!isVisible) return
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(stringResource(text), color = TennisColors.Court, fontSize = 18.sp, modifier = Modifier.background(TennisColors.Ball, RoundedCornerShape(12.dp)).padding(horizontal = 12.dp, vertical = 4.dp))
    }
}
