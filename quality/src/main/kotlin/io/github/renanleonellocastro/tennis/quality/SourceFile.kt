package io.github.renanleonellocastro.tennis.quality

/** A Kotlin source file as lines whose comments and string contents are blanked out. */
class SourceFile(val path: String, text: String) {
    val name: String = path.substringAfterLast('/').removeSuffix(".kt")
    val lines: List<String> = CodeOnly.of(text).lines()

    fun indentOf(index: Int): Int = lines[index].indexOfFirst { !it.isWhitespace() }

    fun isBlank(index: Int): Boolean = lines[index].isBlank()
}
