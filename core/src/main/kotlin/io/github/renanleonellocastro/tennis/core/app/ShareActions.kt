package io.github.renanleonellocastro.tennis.core.app

/** The share screen: open the report on the phone, save the workout in Health Connect, show a code to scan, or finish. */
class ShareActions(private val state: AppState) {
    /** The workout link of the last saved session; null when it has none. */
    val workout: String? get() = state.ports.settings.lastWorkout

    fun openOnPhone(link: String) = state.ports.phone.open(link)

    /** Opens the workout link on the phone, where the Tennis phone app saves it in Health Connect. */
    fun saveWorkout(workout: String) = state.ports.phone.open(workout)

    fun showCode(link: String) = state.show(Screen.Code(link))

    fun backToShare(link: String) = state.show(Screen.Share(link))

    fun done() = state.show(Screen.Home)
}
