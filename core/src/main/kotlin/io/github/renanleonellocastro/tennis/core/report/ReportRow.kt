package io.github.renanleonellocastro.tennis.core.report

/** One row of a report page: a value for me and one for the opponent, or one value for the match. */
data class ReportRow(val label: ReportLabel, val mine: String, val opponents: String = "", val number: Int? = null)
