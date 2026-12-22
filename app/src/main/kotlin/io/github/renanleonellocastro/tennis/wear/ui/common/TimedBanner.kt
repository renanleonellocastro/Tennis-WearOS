package io.github.renanleonellocastro.tennis.wear.ui.common

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.Text
import kotlinx.coroutines.delay

/** A short message in the middle of the screen, shown again for each new [key]; null [visibleMillis] keeps it on. */
@Composable
fun TimedBanner(text: String, key: Any, visibleMillis: Long?) {
    var isVisible by remember(key) { mutableStateOf(true) }
    LaunchedEffect(key) {
        visibleMillis?.let {
            delay(it)
            isVisible = false
        }
    }
    if (isVisible) Banner(text)
}

@Composable
private fun Banner(text: String) {
    val shape = RoundedCornerShape(12.dp)
    val look = Modifier.border(3.dp, Color.Black, shape).background(TennisColors.Ball, shape)
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text, color = TennisColors.Court, fontSize = 18.sp, modifier = look.padding(horizontal = 12.dp, vertical = 4.dp))
    }
}
