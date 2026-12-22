package io.github.renanleonellocastro.tennis.core.model

/** The match_setup word of the activity file, which the share link carries as `setup`. */
object SetupWord {
    const val FORMAT_VERSION = 1
    private const val FORMAT_SHIFT = 4
    private const val NO_ADVANTAGE_SHIFT = 7
    private const val DETAILED_SHIFT = 8
    private const val FIRST_SERVER_SHIFT = 9
    private const val SURFACE_SHIFT = 10
    private const val KIND_SHIFT = 12

    fun of(setup: MatchSetup, tags: MatchTags): Int =
        FORMAT_VERSION or (setup.format.code shl FORMAT_SHIFT) or
            (bit(setup.isNoAdvantage) shl NO_ADVANTAGE_SHIFT) or (bit(setup.isDetailed) shl DETAILED_SHIFT) or
            (setup.firstServer shl FIRST_SERVER_SHIFT) or (tags.surface.code shl SURFACE_SHIFT) or
            (tags.kind.code shl KIND_SHIFT)

    private fun bit(flag: Boolean): Int = if (flag) 1 else 0
}
