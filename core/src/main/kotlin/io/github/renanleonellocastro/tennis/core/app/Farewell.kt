package io.github.renanleonellocastro.tennis.core.app

/** The message that says goodbye to a session for a moment: saved or discarded. */
enum class Farewell {
    SAVED,
    DISCARDED,
    ;

    companion object {
        const val VISIBLE_MILLIS = 2000L
    }
}
