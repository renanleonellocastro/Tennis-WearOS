package io.github.renanleonellocastro.tennis.core.support

import io.github.renanleonellocastro.tennis.core.session.MatchStore
import io.github.renanleonellocastro.tennis.core.session.StoredMatch

/** Keeps the stored match in memory and counts the saves. */
class MemoryStore(var match: StoredMatch? = null) : MatchStore {
    var saves = 0

    override fun save(match: StoredMatch) {
        this.match = match
        saves++
    }

    override fun load(): StoredMatch? = match

    override fun clear() {
        match = null
    }
}
