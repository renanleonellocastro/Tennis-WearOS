package io.github.renanleonellocastro.tennis.quality

import java.io.File

/** The rules every production source file follows (docs/QUALITY.md). */
class QualityGate(private val rules: List<Rule>) {
    fun check(files: List<SourceFile>): List<Violation> = files.flatMap { file -> rules.flatMap { it.check(file) } }

    /** Prints every violation in the folders and a summary; returns the exit code of the process. */
    fun run(folders: List<String>, print: (String) -> Unit): Int {
        val violations = check(sourcesUnder(folders))
        violations.forEach { print(it.toString()) }
        print("Quality gate: ${violations.size} violation(s) in ${folders.joinToString()}")
        return if (violations.isEmpty()) 0 else 1
    }

    companion object {
        const val FUNCTION_LINE_LIMIT = 10

        val STANDARD = QualityGate(listOf(FunctionLengthRule(FUNCTION_LINE_LIMIT), ClassPerFileRule()))

        /** The Kotlin files under the given folders, in a stable order. */
        fun sourcesUnder(folders: List<String>): List<SourceFile> = folders.flatMap { folder ->
            File(folder).walkTopDown().filter { it.isFile && it.extension == "kt" }.sortedBy { it.path }
                .map { SourceFile(it.path, it.readText()) }.toList()
        }
    }
}
