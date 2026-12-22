package io.github.renanleonellocastro.tennis.core.app

/** Opens a link in the browser of the paired phone. */
fun interface PhonePort {
    fun open(link: String)
}
