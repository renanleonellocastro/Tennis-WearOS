package io.github.renanleonellocastro.tennis.core.share

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Test

class RawDeflateTest {
    @Test
    fun `text comes back from its packing, which is plain base64url`() {
        val text = "{\"score\":\"6-2 7-6(7-5)\",\"name\":\"Zoë\"}".repeat(20)
        val packed = RawDeflate.pack(text)
        assertFalse(packed.any { it == '+' || it == '/' || it == '=' })
        assertEquals(text, RawDeflate.unpack(packed))
    }
}
