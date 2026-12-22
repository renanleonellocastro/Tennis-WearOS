package io.github.renanleonellocastro.tennis.quality

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import java.io.File

class QualityGateTest {
    @TempDir
    lateinit var folder: File

    private fun write(name: String, code: String) = File(folder, name).also { it.parentFile.mkdirs() }.writeText(code)

    @Test
    fun `a clean folder passes and prints a summary`() {
        write("deep/Clean.kt", "class Clean")
        write("notes.txt", "class Ignored\nclass Twice")
        val printed = mutableListOf<String>()
        assertEquals(0, QualityGate.STANDARD.run(listOf(folder.path), printed::add))
        assertEquals(listOf("Quality gate: 0 violation(s) in ${folder.path}"), printed)
    }

    @Test
    fun `a broken rule fails the gate and is printed`() {
        write("Wrong.kt", "class Right")
        val printed = mutableListOf<String>()
        assertEquals(1, QualityGate.STANDARD.run(listOf(folder.path), printed::add))
        assertEquals(2, printed.size)
        assertEquals(10, QualityGate.FUNCTION_LINE_LIMIT)
    }
}
