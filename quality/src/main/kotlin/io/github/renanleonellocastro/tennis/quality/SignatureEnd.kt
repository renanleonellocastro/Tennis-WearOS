package io.github.renanleonellocastro.tennis.quality

/** The line where the parameter list of a function closes: the body starts after it. */
object SignatureEnd {
    fun of(file: SourceFile, start: Int): Int {
        var depth = 0
        for (index in start until file.lines.size) {
            for (character in file.lines[index]) {
                depth += DEPTH_CHANGE[character] ?: 0
                if (depth == 0 && character == ')') {
                    return index
                }
            }
        }
        return file.lines.size - 1
    }

    private val DEPTH_CHANGE = mapOf('(' to 1, ')' to -1)
}
