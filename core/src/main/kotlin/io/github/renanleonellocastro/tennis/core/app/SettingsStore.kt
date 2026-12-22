package io.github.renanleonellocastro.tennis.core.app

import io.github.renanleonellocastro.tennis.core.model.MatchSetup
import io.github.renanleonellocastro.tennis.core.model.MatchTags

/** What the app remembers between runs: the last setup, the last tags and the link of the last report. */
interface SettingsStore {
    var setup: MatchSetup
    var tags: MatchTags
    var lastLink: String?
}
