package io.github.renanleonellocastro.tennis.core.session

/** Where the match in progress is kept between runs of the app. */
interface MatchStore {
    fun save(match: StoredMatch)

    /** The stored match, or null when there is none or it cannot be read. */
    fun load(): StoredMatch?

    fun clear()
}
