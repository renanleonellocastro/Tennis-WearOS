package io.github.renanleonellocastro.tennis.core.share

import io.github.renanleonellocastro.tennis.core.model.MatchKind
import io.github.renanleonellocastro.tennis.core.model.MatchTags
import io.github.renanleonellocastro.tennis.core.model.Surface
import io.github.renanleonellocastro.tennis.core.session.ExerciseReading
import io.github.renanleonellocastro.tennis.core.session.SessionFactory
import io.github.renanleonellocastro.tennis.core.support.FakeTime
import io.github.renanleonellocastro.tennis.core.support.MemoryStore
import io.github.renanleonellocastro.tennis.core.support.SampleMatch
import io.github.renanleonellocastro.tennis.core.support.ViewerDecoder
import kotlinx.serialization.json.boolean
import kotlinx.serialization.json.int
import kotlinx.serialization.json.jsonPrimitive
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

/**
 * The share link of the watch, read by the web viewer's own JavaScript: the
 * viewer decodes it, builds its report from it, and writes the very same JSON
 * text and the very same link for that report.
 */
class ViewerContractTest {
    @Test
    fun `the viewer reads a match link and writes the same link back`() {
        val session = SampleMatch.play()
        val fragment = ShareLink.fragment(ShareLink.payload(session.snapshot(MatchTags(Surface.CLAY, MatchKind.MATCH)), ShareLink.UNNAMED, "pt"))
        val decoded = ViewerDecoder.decode(fragment)
        assertEquals(decoded.text("watchText"), decoded.text("viewerText"))
        assertTrue(decoded.getValue("isSameLink").jsonPrimitive.boolean)
        assertEquals(SampleMatch.SCORE, decoded.text("score"))
        assertEquals("me", decoded.text("winner"))
        assertEquals(session.engine.entries.size, decoded.number("points"))
        assertEquals(SampleMatch.GAMES * 4, decoded.number("trackPoints"))
    }

    @Test
    fun `the viewer reads a practice link with names that need escapes`() {
        val time = FakeTime()
        val practice = SessionFactory(time, MemoryStore()).newPractice()
        repeat(3) { practice.hit() }
        practice.miss()
        time.advanceSeconds(30)
        practice.recorder.onReading(ExerciseReading(heartRate = 130))
        practice.closeBlock()
        practice.miss()
        val names = listOf("Zé \"Saque\" Silva", "Ana\n\u0001")
        val decoded = ViewerDecoder.decode(ShareLink.fragment(ShareLink.payload(practice.snapshot(), names, "en")))
        assertEquals(decoded.text("watchText"), decoded.text("viewerText"))
        assertEquals(2, decoded.number("blocks"))
        assertEquals(1, decoded.number("heartPoints"))
    }

    private fun kotlinx.serialization.json.JsonObject.text(key: String): String = getValue(key).jsonPrimitive.content

    private fun kotlinx.serialization.json.JsonObject.number(key: String): Int = getValue(key).jsonPrimitive.int
}
