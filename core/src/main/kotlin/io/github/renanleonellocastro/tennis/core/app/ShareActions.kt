package io.github.renanleonellocastro.tennis.core.app

/** The share screen: open the report on the phone, show it as a code to scan, or finish. */
class ShareActions(private val state: AppState) {
    fun openOnPhone(link: String) = state.ports.phone.open(link)

    fun showCode(link: String) = state.show(Screen.Code(link))

    fun backToShare(link: String) = state.show(Screen.Share(link))

    fun done() = state.show(Screen.Home)
}
