package io.github.renanleonellocastro.tennis.core.session

import io.github.renanleonellocastro.tennis.core.engine.LoggedEntry
import io.github.renanleonellocastro.tennis.core.model.MatchSetup
import io.github.renanleonellocastro.tennis.core.practice.MotionStamp
/** A match in progress as it is kept on the watch after every entry, so it survives the app closing. */
data class StoredMatch(
    val setup: MatchSetup,
    val entries: List<LoggedEntry>,
    val setEnds: List<MotionStamp>,
    val activity: RecordedActivity,
)
