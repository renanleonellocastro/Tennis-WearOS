package io.github.renanleonellocastro.tennis.core.workout

/** What was played: a match, or a practice of hits and misses. */
enum class WorkoutKind(val code: String) {
    MATCH("match"),
    PRACTICE("practice"),
    ;

    companion object {
        fun of(code: String): WorkoutKind = entries.first { it.code == code }
    }
}
