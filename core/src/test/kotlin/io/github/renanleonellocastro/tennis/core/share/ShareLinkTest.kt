package io.github.renanleonellocastro.tennis.core.share

import io.github.renanleonellocastro.tennis.core.support.Inflate
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class ShareLinkTest {
    private val record = ActivityRecord(
        startEpochSeconds = 1_797_000_000,
        totals = ActivityTotals(600, 590, 80, null, 300),
        heart = listOf(HeartSample(0, 100), HeartSample(1, 103), HeartSample(5, 101)),
        gps = emptyList(),
    )
    private val snapshot = Snapshot.of(Snapshot.KIND_PRACTICE, record, PracticePart.of(emptyList()))

    @Test
    fun `the payload keeps the key order of the viewer and packs the heart rate in delta columns`() {
        val expected = """{"v":1,"kind":"practice","start":"2026-12-11T14:40:00+00:00","totals":[600,590,80,null,300],""" +
            """"heart":[101,103,100],"blocks":[],"hr":[[0,1,4],[100,3,-2]],"track":null,"names":["",""],"lang":"en"}"""
        assertEquals(expected, ShareLink.payload(snapshot, ShareLink.UNNAMED, "en"))
    }

    @Test
    fun `the link is the viewer address with the deflated payload in base64url`() {
        val url = ShareLink.url(snapshot, ShareLink.UNNAMED, "pt")
        val fragment = url.removePrefix(ShareLink.VIEWER_URL)
        assertTrue(url.startsWith("https://renanleonellocastro.github.io/Tennis/#r="))
        assertTrue(fragment.removePrefix(ShareLink.FRAGMENT_PREFIX).matches(Regex("[A-Za-z0-9_-]+")))
        assertEquals(ShareLink.payload(snapshot, ShareLink.UNNAMED, "pt"), Inflate.text(fragment))
    }

    @Test
    fun `an activity without a start or heart rate writes nulls`() {
        val bare = record.copy(startEpochSeconds = null, heart = emptyList())
        val payload = ShareLink.payload(Snapshot.of(Snapshot.KIND_PRACTICE, bare, emptyMap()), ShareLink.UNNAMED, "en")
        assertTrue(payload.contains(""""start":null,"""))
        assertTrue(payload.contains(""""heart":null,"hr":[[],[]]"""))
    }
}
