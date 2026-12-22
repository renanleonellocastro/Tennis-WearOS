package io.github.renanleonellocastro.tennis.quality

/** A broken rule, with where it is and what is wrong. */
data class Violation(val path: String, val line: Int, val message: String) {
    override fun toString(): String = "$path:$line: $message"
}
