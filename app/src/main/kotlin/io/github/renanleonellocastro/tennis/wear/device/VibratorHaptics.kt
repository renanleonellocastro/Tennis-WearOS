package io.github.renanleonellocastro.tennis.wear.device

import android.content.Context
import android.os.VibrationEffect
import android.os.Vibrator
import io.github.renanleonellocastro.tennis.core.app.HapticsPort
import io.github.renanleonellocastro.tennis.core.flow.Notice

/** One vibration pattern for each kind of entry, so the player can log without looking. */
class VibratorHaptics(context: Context) : HapticsPort {
    private val vibrator = context.getSystemService(Vibrator::class.java)

    override fun buzz(notice: Notice) {
        vibrator.vibrate(VibrationEffect.createWaveform(PATTERNS.getValue(notice), NO_REPEAT))
    }

    private companion object {
        const val NO_REPEAT = -1

        // Off and on times in milliseconds: the bigger the event, the longer the buzz.
        @JvmField
        val PATTERNS = mapOf(
            Notice.POINT to longArrayOf(0, 60),
            Notice.FAULT to longArrayOf(0, 40, 80, 40),
            Notice.GAME to longArrayOf(0, 200),
            Notice.SET to longArrayOf(0, 200, 120, 200),
            Notice.CHANGE_ENDS to longArrayOf(0, 120, 100, 120, 100, 120),
            Notice.MATCH_OVER to longArrayOf(0, 600),
            Notice.UNDO to longArrayOf(0, 30),
        )
    }
}
