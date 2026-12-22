package io.github.renanleonellocastro.tennis.core.model

/** The surface tag of a saved match, with the codes of the activity file. */
enum class Surface(val code: Int) {
    NOT_SET(0),
    CLAY(1),
    HARD(2),
    GRASS(3),
}
