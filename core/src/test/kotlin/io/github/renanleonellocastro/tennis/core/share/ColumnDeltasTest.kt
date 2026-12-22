package io.github.renanleonellocastro.tennis.core.share

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ColumnDeltasTest {
    @Test
    fun `rows turn into columns of deltas and back`() {
        val rows = listOf(listOf(0, 120), listOf(5, 124), listOf(9, 119))
        val columns = ColumnDeltas.of(rows, 2)
        assertEquals(listOf(listOf(0, 5, 4), listOf(120, 4, -5)), columns)
        assertEquals(rows, ColumnDeltas.restore(columns))
    }

    @Test
    fun `no rows stay no rows`() {
        assertEquals(emptyList<List<Int>>(), ColumnDeltas.restore(ColumnDeltas.of(emptyList(), 3)))
        assertEquals(emptyList<List<Int>>(), ColumnDeltas.restore(emptyList()))
    }
}
