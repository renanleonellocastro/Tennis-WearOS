package io.github.renanleonellocastro.tennis.core.share

import kotlin.math.roundToLong

/** Rounding half to even, as Python and the viewer round averages. */
object HalfEven {
    fun round(value: Double): Int = Math.rint(value).roundToLong().toInt()
}
