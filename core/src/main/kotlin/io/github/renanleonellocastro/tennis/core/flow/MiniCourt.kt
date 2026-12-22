package io.github.renanleonellocastro.tennis.core.flow

import io.github.renanleonellocastro.tennis.core.engine.MatchState
import io.github.renanleonellocastro.tennis.core.model.Player

/**
 * The small court between the scores: the quarter the server stands in, and
 * where each player stands, both on the side the point is served from.
 */
data class MiniCourt(val serve: CourtSpot, val me: CourtSpot, val opponent: CourtSpot) {
    companion object {
        fun of(state: MatchState): MiniCourt =
            MiniCourt(spotOf(state, state.server), spotOf(state, Player.ME), spotOf(state, Player.OPPONENT))

        private fun spotOf(state: MatchState, player: Int): CourtSpot = CourtSpot.of(state.endOf(player), state.serveSide)
    }
}
