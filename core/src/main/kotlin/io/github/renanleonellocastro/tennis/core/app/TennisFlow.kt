package io.github.renanleonellocastro.tennis.core.app

import io.github.renanleonellocastro.tennis.core.session.ExerciseReading

/**
 * The whole app without its screens: the platform hands in its ports, the
 * screens call these actions and redraw when onChange is called.
 */
class TennisFlow(ports: AppPorts, onChange: () -> Unit) {
    val state = AppState(ports, onChange)
    val home = HomeActions(state)
    val setup = SetupActions(state)
    val share = ShareActions(state)

    val screen: Screen get() = state.screen
    val match: ActiveMatch? get() = state.activeMatch
    val practice: ActivePractice? get() = state.activePractice
    val farewell: Farewell? get() = state.farewell

    fun onReading(reading: ExerciseReading) = state.onReading(reading)
}
