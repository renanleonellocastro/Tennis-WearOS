package io.github.renanleonellocastro.tennis.wear.ui.common

import androidx.compose.ui.graphics.Color
import io.github.renanleonellocastro.tennis.core.flow.Tone

/** The colors of the app: a tennis ball on a dark court. */
object TennisColors {
    val Ball = Color(0xFFD4E157)
    val Court = Color(0xFF1B5E20)
    val Text = Color.White
    val Muted = Color(0xFFB0BEC5)
    val Alert = Color(0xFFFFB74D)
    private val TONES = mapOf(Tone.ME to Ball, Tone.OPPONENT to Text, Tone.PAUSED to Alert)

    fun of(tone: Tone): Color = TONES.getValue(tone)
}
