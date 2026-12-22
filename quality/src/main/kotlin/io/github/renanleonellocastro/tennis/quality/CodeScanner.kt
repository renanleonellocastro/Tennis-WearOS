package io.github.renanleonellocastro.tennis.quality

/** Walks a source text once, copying code and blanking comments and literal text. */
class CodeScanner(private val text: String) {
    private val out = StringBuilder()
    private var index = 0

    fun hasMore(): Boolean = index < text.length

    fun result(): String = out.toString()

    fun step() {
        val closer = OPENERS.entries.firstOrNull { text.startsWith(it.key, index) }
        if (closer == null) {
            out.append(text[index++])
            return
        }
        val isComment = closer.key in COMMENTS
        pass(closer.key, isComment)
        blankUntil(closer.value)
        pass(closer.value, isComment)
    }

    /** Copies a quote as it is; blanks a comment mark, keeping a line break. */
    private fun pass(token: String, isComment: Boolean) {
        if (!isAt(token)) {
            return
        }
        if (isComment) blank(token.length) else out.append(token)
        index += if (isComment) 0 else token.length
    }

    private fun blankUntil(closer: String) {
        while (index < text.length && !isAt(closer)) {
            val isEscape = text[index] == '\\' && closer in ESCAPING
            blank(if (isEscape) 2 else 1)
        }
    }

    private fun isAt(closer: String): Boolean = text.startsWith(closer, index)

    private fun blank(count: Int) {
        repeat(minOf(count, text.length - index)) {
            out.append(if (text[index] == '\n') '\n' else ' ')
            index++
        }
    }

    private companion object {
        /** Only plain strings and characters have escapes; a line comment ends at its line break. */
        @JvmField
        val ESCAPING = setOf("\"", "'")

        @JvmField
        val COMMENTS = setOf("//", "/*")
        @JvmField
        val OPENERS = linkedMapOf("\"\"\"" to "\"\"\"", "//" to "\n", "/*" to "*/", "\"" to "\"", "'" to "'")
    }
}
