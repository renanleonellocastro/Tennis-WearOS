package io.github.renanleonellocastro.tennis.core.engine

import io.github.renanleonellocastro.tennis.core.model.OutSide

/**
 * One entry of the point log: the packed entry word, where a ball out went and
 * the seconds since the activity started when it was marked.
 */
data class LoggedEntry(val word: Int, val outSide: Int = OutSide.UNKNOWN, val activitySeconds: Int = 0)
