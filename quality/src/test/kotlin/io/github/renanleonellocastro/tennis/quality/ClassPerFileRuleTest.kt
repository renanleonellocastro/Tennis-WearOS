package io.github.renanleonellocastro.tennis.quality

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ClassPerFileRuleTest {
    private fun check(path: String, code: String): List<String> = ClassPerFileRule().check(SourceFile(path, code)).map { it.toString() }

    @Test
    fun `one class named after its file passes`() {
        assertEquals(emptyList<String>(), check("a/Court.kt", "data class Court(val x: Int) {\n    companion object\n}"))
        assertEquals(emptyList<String>(), check("a/Helpers.kt", "fun helper() = 1"))
    }

    @Test
    fun `a second class and a file named after another name are reported`() {
        val code = "sealed interface Step\nprivate object Other"
        assertEquals(listOf("a/Court.kt:2: Other is a second class in this file", "a/Court.kt:1: the file of Step must be Step.kt"), check("a/Court.kt", code))
    }
}
