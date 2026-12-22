package io.github.renanleonellocastro.tennis.core.share

/** A JSON string as JSON.stringify writes it, lone surrogates escaped as well-formed JSON.stringify does. */
object JsonString {
    private val SHORT_ESCAPES = mapOf('"' to "\\\"", '\\' to "\\\\", '\b' to "\\b", '\u000C' to "\\f",
        '\n' to "\\n", '\r' to "\\r", '\t' to "\\t")
    private const val FIRST_PRINTABLE = ' '

    fun write(out: StringBuilder, text: String) {
        out.append('"')
        text.forEachIndexed { index, character -> out.append(escaped(text, index, character)) }
        out.append('"')
    }

    private fun escaped(text: String, index: Int, character: Char): String = SHORT_ESCAPES[character]
        ?: if (character < FIRST_PRINTABLE || isLoneSurrogate(text, index)) unicodeEscape(character) else character.toString()

    private fun unicodeEscape(character: Char): String = "\\u%04x".format(character.code)

    private fun isLoneSurrogate(text: String, index: Int): Boolean {
        val character = text[index]
        if (character.isHighSurrogate()) {
            return text.getOrNull(index + 1)?.isLowSurrogate() != true
        }
        return character.isLowSurrogate() && text.getOrNull(index - 1)?.isHighSurrogate() != true
    }
}
