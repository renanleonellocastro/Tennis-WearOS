package io.github.renanleonellocastro.tennis.core.model

/** The kind tag of a saved match, with the codes of the activity file. */
enum class MatchKind(val code: Int) {
    NOT_SET(0),
    MATCH(1),
    FRIENDLY(2),
}
