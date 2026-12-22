package io.github.renanleonellocastro.tennis.core.flow

import io.github.renanleonellocastro.tennis.core.engine.MatchState
import io.github.renanleonellocastro.tennis.core.model.Player

/** What the next point can decide and for whom: the biggest stake first, in the color of the player who holds it. */
data class PressureCall(val pressure: Pressure, val player: Int) {
    val tone: Tone get() = Tone.of(player)

    companion object {
        fun of(state: MatchState): PressureCall? = listOf(Player.ME, Player.OPPONENT).firstNotNullOfOrNull { player ->
            pressureOf(state, player)?.let { PressureCall(it, player) }
        }

        private fun pressureOf(state: MatchState, player: Int): Pressure? = when {
            state.hasMatchPoint(player) -> Pressure.MATCH_POINT
            state.hasSetPoint(player) -> Pressure.SET_POINT
            state.hasBreakPoint(player) -> Pressure.BREAK_POINT
            else -> null
        }
    }
}
