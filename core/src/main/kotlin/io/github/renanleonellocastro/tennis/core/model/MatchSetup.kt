package io.github.renanleonellocastro.tennis.core.model

/** The choices of the setup screen. Together with the point log it fully describes a match. */
data class MatchSetup(
    val format: MatchFormat = MatchFormat.BEST_OF_3,
    val isNoAdvantage: Boolean = false,
    val isDetailed: Boolean = false,
    val firstServer: Int = Player.ME,
    val usesGps: Boolean = false,
) {
    val config: MatchConfig get() = MatchConfig(format, isNoAdvantage, firstServer)
}
