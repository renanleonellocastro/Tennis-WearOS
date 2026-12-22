package io.github.renanleonellocastro.tennis.wear.ui

import android.view.KeyEvent
import io.github.renanleonellocastro.tennis.core.app.Screen
import io.github.renanleonellocastro.tennis.core.app.TennisFlow

/**
 * The extra buttons some watches have, for logging without looking: on the
 * match the first is a serve fault and the second undoes; in practice the
 * first closes the block and the second undoes.
 */
class StemKeys(private val flow: TennisFlow) {
    fun onKey(keyCode: Int): Boolean {
        val action = actionFor(flow.screen, keyCode) ?: return false
        action()
        return true
    }

    private fun actionFor(screen: Screen, keyCode: Int): (() -> Unit)? = when (screen) {
        Screen.Match -> flow.match?.play?.let { play -> keyed(keyCode, play::fault, play::back) }
        Screen.Practice -> flow.practice?.actions?.let { practice -> keyed(keyCode, practice::nextBlock, practice::undo) }
        else -> null
    }

    private fun keyed(keyCode: Int, first: () -> Unit, second: () -> Unit): (() -> Unit)? =
        mapOf(KeyEvent.KEYCODE_STEM_1 to first, KeyEvent.KEYCODE_STEM_2 to second)[keyCode]
}
