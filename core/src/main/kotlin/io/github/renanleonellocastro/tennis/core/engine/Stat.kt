package io.github.renanleonellocastro.tennis.core.engine

import io.github.renanleonellocastro.tennis.core.model.Ending

/** The counters kept for each player, in the order of the statistics field of the activity file. */
enum class Stat {
    SERVICE_POINTS,
    FIRST_SERVES_IN,
    FIRST_SERVE_POINTS_WON,
    SECOND_SERVE_POINTS_WON,
    DOUBLE_FAULTS,
    SERVICE_GAMES_PLAYED,
    SERVICE_GAMES_WON,
    BREAK_POINT_CHANCES,
    BREAK_POINTS_WON,
    POINTS_WON,
    LONGEST_RUN,
    WINNERS,
    ACES,
    ERRORS_NET,
    ERRORS_OUT,
    ;

    companion object {
        /** The four ending counters keep the order of the ending codes. */
        fun forEnding(ending: Int): Stat = entries[WINNERS.ordinal + ending - Ending.WINNER]
    }
}
