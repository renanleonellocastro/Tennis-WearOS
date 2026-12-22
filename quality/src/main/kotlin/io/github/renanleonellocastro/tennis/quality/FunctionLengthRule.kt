package io.github.renanleonellocastro.tennis.quality

/**
 * Every function body has at most `limit` lines. The body is every line after
 * the end of the signature that is indented deeper than the `fun` keyword;
 * blank lines and comment lines do not count, and neither does a signature
 * split over several lines.
 */
class FunctionLengthRule(private val limit: Int) : Rule {
    override fun check(file: SourceFile): List<Violation> = file.lines.indices.mapNotNull { start ->
        DECLARATION.find(file.lines[start])?.let { violationAt(file, start, it.groupValues[1]) }
    }

    private fun violationAt(file: SourceFile, start: Int, name: String): Violation? {
        val length = bodyLength(file, start)
        return if (length > limit) Violation(file.path, start + 1, "fun $name has $length lines, over $limit") else null
    }

    private fun bodyLength(file: SourceFile, start: Int): Int {
        val indent = file.indentOf(start)
        var index = SignatureEnd.of(file, start) + 1
        var length = 0
        while (index < file.lines.size && (file.isBlank(index) || file.indentOf(index) > indent)) {
            if (!file.isBlank(index)) length++
            index++
        }
        return length
    }

    private companion object {
        @JvmField
        val DECLARATION = Regex("""^\s*(?:[\w@]+(?:\([^)]*\))?\s+)*fun\s+(?:<[^>]*>\s*)?(?:[\w.]+\.)?(\w+)""")
    }
}
