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

    /** How long the notice shows; null keeps it until the next entry. The change of ends is read on the way to the bench. */
    val visibleMillis: Long? get() = if (this == CHANGE_ENDS) null else VISIBLE_MILLIS

    companion object {
        const val VISIBLE_MILLIS = 4000L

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
