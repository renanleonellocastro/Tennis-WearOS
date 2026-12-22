package io.github.renanleonellocastro.tennis.core.share

/**
 * Rows of numbers turned into columns of deltas, as the viewer packs the heart
 * rate and the court track: neighbors are close, so the text compresses better.
 */
object ColumnDeltas {
    fun of(rows: List<List<Int>>, width: Int): List<List<Int>> = List(width) { column ->
        deltas(rows.map { row -> row[column] })
    }

    /** The rows back from their columns of deltas. */
    fun restore(columns: List<List<Int>>): List<List<Int>> {
        val sums = columns.map(::runningSums)
        return List(sums.firstOrNull()?.size ?: 0) { row -> sums.map { it[row] } }
    }

    private fun runningSums(deltas: List<Int>): List<Int> = deltas.runningReduce(Int::plus)

    private fun deltas(values: List<Int>): List<Int> =
        values.mapIndexed { index, value -> if (index == 0) value else value - values[index - 1] }
}
