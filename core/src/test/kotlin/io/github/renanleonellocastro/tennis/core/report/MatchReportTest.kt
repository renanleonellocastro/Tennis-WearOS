package io.github.renanleonellocastro.tennis.core.report

import io.github.renanleonellocastro.tennis.core.share.ActivityRecord
import io.github.renanleonellocastro.tennis.core.share.ActivityTotals
import io.github.renanleonellocastro.tennis.core.share.HeartSample
import io.github.renanleonellocastro.tennis.core.support.Play
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class MatchReportTest {
    private val totals = ActivityTotals(700, 650, 90, 800, 500)

    private fun report(script: String, isDetailed: Boolean, heart: List<HeartSample> = emptyList()): List<ReportPage> {
        val engine = Play.engine(script)
        return MatchReport(engine.state, engine.statistics, ActivityRecord(null, totals, heart, emptyList()), isDetailed).pages()
    }

    @Test
    fun `a detailed match has six pages and a simple one five`() {
        assertEquals(ReportTitle.entries, report("", isDetailed = true).map { it.title })
        assertEquals(5, report("", isDetailed = false).size)
    }

    @Test
    fun `the score page lists each set and the points won`() {
        val rows = report(Play.games('M', 6) + "OO", isDetailed = false).first().rows
        assertEquals(ReportRow(ReportLabel.SET, "6", "0", 1), rows[0])
        assertEquals(ReportRow(ReportLabel.POINTS_WON, "24", "2"), rows[1])
    }

    @Test
    fun `values the match did not give show a dash`() {
        val pages = report("", isDetailed = true)
        val serve = pages[1].rows
        assertEquals("--", serve[1].mine)
        val body = pages[5].rows
        assertEquals(listOf("--", "--", "--", "90"), body.map { it.mine })
        assertEquals("--", pages[4].rows[3].mine)
    }

    @Test
    fun `the body page averages the heart rate`() {
        val body = report("MM", isDetailed = false, heart = listOf(HeartSample(0, 100), HeartSample(1, 111))).last().rows
        assertEquals(listOf("105", "111"), body.take(2).map { it.mine })
        assertEquals("10:50", report("", isDetailed = false)[3].rows[0].mine)
    }

    @Test
    fun `value texts`() {
        assertEquals("3/4", ReportValues.ratio(3, 4))
        assertEquals("67%", ReportValues.percent(2, 3))
        assertEquals("12s", ReportValues.seconds(12.4))
        assertEquals("7", ReportValues.count(7))
    }
}
