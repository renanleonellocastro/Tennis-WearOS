package io.github.renanleonellocastro.tennis.core.app

import io.github.renanleonellocastro.tennis.core.flow.Notice

/** A vibration for each kind of entry, so the player can log without looking. */
fun interface HapticsPort {
    fun buzz(notice: Notice)
}
