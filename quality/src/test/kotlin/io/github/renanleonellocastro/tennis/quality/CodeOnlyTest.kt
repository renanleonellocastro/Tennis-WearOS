package io.github.renanleonellocastro.tennis.quality

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class CodeOnlyTest {
    @Test
    fun `blanks comments and keeps their line breaks`() {
        assertEquals("val a = 1    \n  \n  \nval b", CodeOnly.of("val a = 1 //x\n/*\n*/\nval b"))
    }

    @Test
    fun `blanks the text of strings and characters, escapes included`() {
        val input = "f(\"a\\\"(\", '\\'', \"\"\" ( \n )\"\"\")"
        assertEquals("f(\"    \", '  ', \"\"\"   \n  \"\"\")", CodeOnly.of(input))
        assertEquals("x(\"  \")", CodeOnly.of("x(\"()\")"))
        assertEquals("'  '", CodeOnly.of("'\\n'"))
    }

    @Test
    fun `an unclosed literal runs to the end of the text`() {
        assertEquals("\"   ", CodeOnly.of("\"abc"))
        assertEquals("\"  ", CodeOnly.of("\"a\\"))
        assertEquals("   ", CodeOnly.of("// "))
        assertEquals("     \nx", CodeOnly.of("// a\\\nx"))
    }
}
