package io.github.renanleonellocastro.tennis.core.model

/**
 * One point log entry packed into an Int, exactly as word 1 of a point log slot
 * of the Garmin app (docs/DATA_FORMAT.md of the Tennis repository):
 * bits 0 to 1 result (0 serve fault, 1 point for me, 2 point for the opponent),
 * bits 2 to 4 ending, bits 5 to 12 heart rate, bits 13 to 27 match clock seconds.
 */
object PointEntry {
    const val RESULT_FAULT = 0
    private const val RESULT_MASK = 0x3
    private const val ENDING_SHIFT = 2
    private const val ENDING_MASK = 0x7
    private const val HEART_RATE_SHIFT = 5
    const val HEART_RATE_MAX = 0xFF
    private const val TIME_SHIFT = 13
    const val TIME_MAX = 0x7FFF

    fun fault(time: Int, heartRate: Int?): Int = pack(RESULT_FAULT, Ending.NONE, time, heartRate)

    fun point(winner: Int, ending: Int, time: Int, heartRate: Int?): Int = pack(winner + 1, ending, time, heartRate)

    private fun pack(result: Int, ending: Int, time: Int, heartRate: Int?): Int {
        val beats = (heartRate ?: 0).coerceIn(0, HEART_RATE_MAX)
        return result or (ending shl ENDING_SHIFT) or (beats shl HEART_RATE_SHIFT) or
            (time.coerceIn(0, TIME_MAX) shl TIME_SHIFT)
    }

    fun isFault(entry: Int): Boolean = entry and RESULT_MASK == RESULT_FAULT

    /** Only meaningful for an entry that is not a fault. */
    fun winner(entry: Int): Int = (entry and RESULT_MASK) - 1

    fun ending(entry: Int): Int = (entry shr ENDING_SHIFT) and ENDING_MASK

    fun time(entry: Int): Int = (entry shr TIME_SHIFT) and TIME_MAX

    fun heartRate(entry: Int): Int? = ((entry shr HEART_RATE_SHIFT) and HEART_RATE_MAX).takeIf { it != 0 }
}
