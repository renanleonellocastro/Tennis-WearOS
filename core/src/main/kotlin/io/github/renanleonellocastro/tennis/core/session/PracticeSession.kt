package io.github.renanleonellocastro.tennis.core.session

import io.github.renanleonellocastro.tennis.core.practice.PracticeBlock
import io.github.renanleonellocastro.tennis.core.practice.PracticeLog
import io.github.renanleonellocastro.tennis.core.share.PracticePart
import io.github.renanleonellocastro.tennis.core.share.Snapshot
import io.github.renanleonellocastro.tennis.core.workout.Workout
import io.github.renanleonellocastro.tennis.core.workout.WorkoutFactory

/** A practice being recorded: free counters in blocks, with the activity clocks and sensors. */
class PracticeSession(val recorder: ActivityRecorder) {
    val log = PracticeLog(recorder.motionStamp())

    val isPaused: Boolean get() = recorder.clock.isPaused

    fun hit() = log.hit()

    fun miss() = log.miss()

    fun undo(): Boolean = log.undo()

    fun closeBlock(): Boolean = log.closeBlock(recorder.motionStamp())

    fun pause() = recorder.clock.pause()

    fun resume() = recorder.clock.resume()

    fun blocks(): List<PracticeBlock> = log.blocks(recorder.motionStamp())

    /** The practice as a health app stores it, with one lap per block. */
    fun workout(): Workout? = WorkoutFactory.practice(recorder.record(), blocks())

    fun snapshot(): Snapshot = Snapshot.of(Snapshot.KIND_PRACTICE, recorder.record(), PracticePart.of(blocks()))
}
