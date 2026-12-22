package io.github.renanleonellocastro.tennis.wear.ui.common

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay

private const val SECOND_MILLIS = 1000L

/** Draws [content] again once a second, so a clock on screen keeps moving; it gets the seconds counted so far. */
@Composable
fun EverySecond(content: @Composable (tick: Int) -> Unit) {
    var tick by remember { mutableIntStateOf(0) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(SECOND_MILLIS)
            tick++
        }
    }
    content(tick)
}
