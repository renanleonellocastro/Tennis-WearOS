package io.github.renanleonellocastro.tennis.core.flow

import io.github.renanleonellocastro.tennis.core.engine.CourtEnd
import io.github.renanleonellocastro.tennis.core.engine.ServeSide

/** A quarter of the mini court, seen from above with the near end at the bottom. */
data class CourtSpot(val isNear: Boolean, val isRight: Boolean) {
    companion object {
        /** Facing the net, the deuce side is on the right: the right of the screen at the near end, the left at the far end. */
        fun of(end: CourtEnd, side: ServeSide): CourtSpot {
            val isNear = end == CourtEnd.NEAR
            return CourtSpot(isNear, isNear == (side == ServeSide.DEUCE))
        }
    }
}
