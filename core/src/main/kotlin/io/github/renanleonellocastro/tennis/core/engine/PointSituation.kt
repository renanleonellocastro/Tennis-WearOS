package io.github.renanleonellocastro.tennis.core.engine

import io.github.renanleonellocastro.tennis.core.model.Player
import io.github.renanleonellocastro.tennis.core.model.PointEntry

/** What was at stake before an entry that ends a point: who served, on which serve, and the pressure. */
data class PointSituation(
    val server: Int,
    val winner: Int,
    val wasSecondServe: Boolean,
    val wasTieBreak: Boolean,
    val breakPointHolder: Int,
    val wasDecidingPoint: Boolean,
) {
    companion object {
        fun before(state: MatchState, entry: Int): PointSituation {
            val receiver = state.receiver
            val holder = if (!state.isTieBreak && state.hasGamePoint(receiver)) receiver else Player.NONE
            return PointSituation(
                server = state.server,
                winner = state.pointWinner(entry),
                wasSecondServe = state.isSecondServe,
                wasTieBreak = state.isTieBreak,
                breakPointHolder = holder,
                wasDecidingPoint = PointEntry.heartRate(entry) != null && isDeciding(state, holder),
            )
        }

        private fun isDeciding(state: MatchState, holder: Int): Boolean =
            holder != Player.NONE || state.hasSetPoint(Player.ME) || state.hasSetPoint(Player.OPPONENT)
    }
}
