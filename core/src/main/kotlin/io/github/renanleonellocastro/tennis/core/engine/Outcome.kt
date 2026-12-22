package io.github.renanleonellocastro.tennis.core.engine

/** What one applied log entry did, as flags that add up: the point that ends a set is POINT, GAME and SET. */
object Outcome {
    const val FAULT = 0
    const val POINT = 1
    const val GAME = 2
    const val SET = 4
    const val MATCH = 8

    fun has(outcome: Int, flag: Int): Boolean = outcome and flag != 0
}
