package io.github.renanleonellocastro.tennis.core.flow

import io.github.renanleonellocastro.tennis.core.engine.MatchState
import io.github.renanleonellocastro.tennis.core.engine.Outcome

/** A short notice and its vibration after an entry, the biggest event first; UNDO follows a correction. */
enum class Notice {
    POINT,
    FAULT,
    GAME,
    SET,
    CHANGE_ENDS,
    MATCH_OVER,
    UNDO,
    ;

    companion object {
        fun of(outcome: Int, state: MatchState): Notice = when {
            Outcome.has(outcome, Outcome.MATCH) -> MATCH_OVER
            state.isChangeOfEndsDue -> CHANGE_ENDS
            Outcome.has(outcome, Outcome.SET) -> SET
            Outcome.has(outcome, Outcome.GAME) -> GAME
            Outcome.has(outcome, Outcome.POINT) -> POINT
            else -> FAULT
        }
    }
}
