package io.github.renanleonellocastro.tennis.phone.save

/** What the save flow needs from its screen. */
interface SaveScreen {
    fun show(status: SaveStatus)

    fun askPermissions(permissions: Set<String>)
}
