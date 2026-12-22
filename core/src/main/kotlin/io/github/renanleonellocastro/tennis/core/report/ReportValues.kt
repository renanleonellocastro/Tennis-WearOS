package io.github.renanleonellocastro.tennis.core.report

/** How report values are written; a value the watch could not work out shows a dash. */
object ReportValues {
    const val UNKNOWN = "--"
    private const val PERCENT = 100

    fun count(value: Int?): String = if (value == null) UNKNOWN else value.toString()

    /** For example 12/20, the part over the whole. */
    fun ratio(part: Int, whole: Int): String = "$part/$whole"

    fun percent(part: Int, whole: Int): String = if (whole == 0) UNKNOWN else "${(part * PERCENT + whole / 2) / whole}%"

    fun seconds(value: Double): String = if (value == 0.0) UNKNOWN else "%.0fs".format(value)
}
