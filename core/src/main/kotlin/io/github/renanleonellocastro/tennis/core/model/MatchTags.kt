package io.github.renanleonellocastro.tennis.core.model

/** The tags chosen when a match is saved. */
data class MatchTags(val surface: Surface = Surface.NOT_SET, val kind: MatchKind = MatchKind.NOT_SET)
