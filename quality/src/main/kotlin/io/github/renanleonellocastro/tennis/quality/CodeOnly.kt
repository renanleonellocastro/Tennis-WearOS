package io.github.renanleonellocastro.tennis.quality

/**
 * Blanks out comments and the contents of strings and characters, keeping the
 * line breaks, so the rules see only code. Raw strings and templates are kept
 * simple: their text is blanked, their quotes stay.
 */
object CodeOnly {
    fun of(text: String): String {
        val scanner = CodeScanner(text)
        while (scanner.hasMore()) {
            scanner.step()
        }
        return scanner.result()
    }
}
