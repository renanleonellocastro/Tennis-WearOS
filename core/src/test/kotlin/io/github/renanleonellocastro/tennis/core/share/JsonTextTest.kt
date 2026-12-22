package io.github.renanleonellocastro.tennis.core.share

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class JsonTextTest {
    @Test
    fun `writes values as JSON stringify does`() {
        val value = linkedMapOf("a" to listOf(1, -2L, null, true), "b" to mapOf("c" to "d"), "e" to emptyList<Int>())
        assertEquals("""{"a":[1,-2,null,true],"b":{"c":"d"},"e":[]}""", JsonText.of(value))
    }

    @Test
    fun `escapes quotes, backslashes and control characters`() {
        assertEquals("\"\\\"\\\\\\b\\f\\n\\r\\t\\u0001\u007f é\"", JsonText.of("\"\\\b\u000C\n\r\t\u0001\u007f é"))
    }

    @Test
    fun `keeps surrogate pairs and escapes lone surrogates`() {
        assertEquals("\"\uD83C\uDFBE\"", JsonText.of("\uD83C\uDFBE"))
        assertEquals("\"\\ud83c.\\udfbe\\udfbe\"", JsonText.of("\uD83C.\uDFBE\uDFBE"))
        assertEquals("\"\\ud83c\"", JsonText.of("\uD83C"))
        assertEquals("\"\\udfbe\"", JsonText.of("\uDFBE"))
    }

    @Test
    fun `refuses what JSON cannot carry`() {
        assertThrows<IllegalArgumentException> { JsonText.of(1.5) }
    }
}
