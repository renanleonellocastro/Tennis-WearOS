package io.github.renanleonellocastro.tennis.quality

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class FunctionLengthRuleTest {
    private val rule = FunctionLengthRule(limit = 2)

    private fun check(code: String): List<String> = rule.check(SourceFile("src/Sample.kt", code.trimIndent())).map { it.toString() }

    @Test
    fun `a block body over the limit is reported with its name and line`() {
        val code = """
            class Sample {
                fun long() {
                    one()
                    two()
                    three()
                }
            }
        """
        assertEquals(listOf("src/Sample.kt:2: fun long has 3 lines, over 2"), check(code))
    }

    @Test
    fun `blank lines, comments and a signature over several lines do not count`() {
        val code = """
            private fun short(
                first: Int,
                second: Int,
            ): Int {
                // why
                one()

                return two()
            }
        """
        assertEquals(emptyList<String>(), check(code))
    }

    @Test
    fun `an expression body counts the lines after the signature`() {
        val code = """
            override fun <T> Sample.listed(): List<T> = listOf(
                one(),
                two(),
                three(),
            )
        """
        assertEquals(listOf("src/Sample.kt:1: fun listed has 3 lines, over 2"), check(code))
    }

    @Test
    fun `a function without a body, or one at the end of the file, is measured too`() {
        assertEquals(emptyList<String>(), check("interface Sample {\n    fun none(): Int\n}"))
        assertEquals(emptyList<String>(), check("@Suppress(\"x\") fun open(\n  a: Int"))
        assertEquals(emptyList<String>(), check("fun open(\n  a: Int"))
    }
}
