package io.github.renanleonellocastro.tennis.core.app

import io.github.renanleonellocastro.tennis.core.model.MatchSetup
import io.github.renanleonellocastro.tennis.core.model.MatchTags

/** What the app remembers between runs: the last setup, the last tags and the links of the last report. */
interface SettingsStore {
    var setup: MatchSetup
    var tags: MatchTags
    var lastLink: String?

    /** The workout link of the last saved session, to save it in Health Connect from the phone. */
    var lastWorkout: String?
}
