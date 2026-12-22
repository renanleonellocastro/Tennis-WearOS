package io.github.renanleonellocastro.tennis.quality

/** One rule of docs/QUALITY.md, checked on one source file. */
fun interface Rule {
    fun check(file: SourceFile): List<Violation>
}
