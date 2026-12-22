package io.github.renanleonellocastro.tennis.core.app

import io.github.renanleonellocastro.tennis.core.session.PracticeSession

/** A practice in progress and the actions of its screens. */
class ActivePractice(state: AppState, val session: PracticeSession) {
    val actions = PracticeActions(state, session)
}
