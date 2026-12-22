package io.github.renanleonellocastro.tennis.core.app

import io.github.renanleonellocastro.tennis.core.flow.PointInput
import io.github.renanleonellocastro.tennis.core.session.MatchSession

/** A match in progress and the actions of its screens. */
class ActiveMatch(state: AppState, val session: MatchSession) {
    val play = MatchActions(state, session, PointInput(session))
    val menu = MatchMenuActions(state, session, play)
    val final = FinalActions(state, session, play)
}
