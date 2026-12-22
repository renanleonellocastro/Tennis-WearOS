package io.github.renanleonellocastro.tennis.core.practice

/**
 * The counters of a practice: the hits and misses of the open block and every
 * block closed before it. A closed block is final.
 */
class PracticeLog(private var blockStart: MotionStamp = MotionStamp(0, null, null)) {
    private val closed = mutableListOf<PracticeBlock>()
    private val trail = mutableListOf<Boolean>()

    val hits: Int get() = trail.count { it }
    val misses: Int get() = trail.size - hits
    val blockNumber: Int get() = closed.size + 1
    val closedBlocks: List<PracticeBlock> get() = closed.toList()

    fun hit() {
        trail.add(true)
    }

    fun miss() {
        trail.add(false)
    }

    /** Takes back the last entry of the open block. False when it has none. */
    fun undo(): Boolean = trail.removeLastOrNull() != null

    /** Closes the open block. False for a block with no entries, so no empty block is left behind. */
    fun closeBlock(now: MotionStamp): Boolean {
        if (trail.isEmpty()) {
            return false
        }
        closed.add(openBlock(now))
        trail.clear()
        blockStart = now
        return true
    }

    /** Every closed block and the open one when it has entries, as the summary and the share link show them. */
    fun blocks(now: MotionStamp): List<PracticeBlock> = if (trail.isEmpty()) closedBlocks else closed + openBlock(now)

    private fun openBlock(now: MotionStamp): PracticeBlock = PracticeBlock(
        hits = hits,
        misses = misses,
        durationSeconds = MotionSplit.seconds(blockStart, now),
        steps = MotionSplit.steps(blockStart, now),
        distanceMeters = MotionSplit.meters(blockStart, now),
    )
}
