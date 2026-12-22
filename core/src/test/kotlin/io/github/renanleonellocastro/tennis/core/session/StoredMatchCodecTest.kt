package io.github.renanleonellocastro.tennis.core.session

import io.github.renanleonellocastro.tennis.core.engine.LoggedEntry
import io.github.renanleonellocastro.tennis.core.model.MatchFormat
import io.github.renanleonellocastro.tennis.core.model.MatchSetup
import io.github.renanleonellocastro.tennis.core.model.OutSide
import io.github.renanleonellocastro.tennis.core.model.Player
import io.github.renanleonellocastro.tennis.core.practice.MotionStamp
import io.github.renanleonellocastro.tennis.core.share.GpsSample
import io.github.renanleonellocastro.tennis.core.share.HeartSample
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class StoredMatchCodecTest {
    private val match = StoredMatch(
        setup = MatchSetup(MatchFormat.PRO_SET, isNoAdvantage = true, isDetailed = true, firstServer = Player.OPPONENT, usesGps = true),
        entries = listOf(LoggedEntry(1234, OutSide.WIDE_RIGHT, 56)),
        setEnds = listOf(MotionStamp(0, null, null), MotionStamp(900, 1200, 800)),
        activity = RecordedActivity(1_797_000_000, ClockOffset(950, 940), 300, 1300, 850, listOf(HeartSample(3, 120)), listOf(GpsSample(4, -23.5, -46.6))),
    )

    @Test
    fun `every field survives a round trip through text`() {
        assertEquals(match, StoredMatchCodec.decode(StoredMatchCodec.encode(match)))
    }

    @Test
    fun `a set end without its time is damage`() {
        val damaged = StoredMatchCodec.encode(match).replace("[0,null,null]", "[null,null,null]")
        assertNull(StoredMatchCodec.decode(damaged))
    }
}
