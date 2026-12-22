package io.github.renanleonellocastro.tennis.core.session

import io.github.renanleonellocastro.tennis.core.engine.EntryStamp
import io.github.renanleonellocastro.tennis.core.engine.LoggedEntry
import io.github.renanleonellocastro.tennis.core.engine.MatchEngine
import io.github.renanleonellocastro.tennis.core.engine.Outcome
import io.github.renanleonellocastro.tennis.core.engine.ScoreFixer
import io.github.renanleonellocastro.tennis.core.flow.ScoreText
import io.github.renanleonellocastro.tennis.core.model.Ending
import io.github.renanleonellocastro.tennis.core.model.MatchSetup
import io.github.renanleonellocastro.tennis.core.model.MatchTags
import io.github.renanleonellocastro.tennis.core.model.OutSide
import io.github.renanleonellocastro.tennis.core.model.SetupWord
import io.github.renanleonellocastro.tennis.core.practice.MotionStamp
import io.github.renanleonellocastro.tennis.core.share.MatchPart
import io.github.renanleonellocastro.tennis.core.share.Snapshot
import io.github.renanleonellocastro.tennis.core.workout.Workout
import io.github.renanleonellocastro.tennis.core.workout.WorkoutFactory

/**
 * A match being played: the scoring engine, the activity clocks and sensors,
 * and the moments each set ended. Every change is stored at once.
 */
class MatchSession(
    val setup: MatchSetup,
    val recorder: ActivityRecorder,
    private val store: MatchStore,
    entries: List<LoggedEntry>,
    setEnds: List<MotionStamp>,
) {
    val engine = MatchEngine(setup.config, entries)
    private val setEnds = setEnds.toMutableList()

    val isPaused: Boolean get() = recorder.clock.isPaused

    /** Logs a serve fault and returns its Outcome flags, or null when the match is over. */
    fun fault(): Int? = logged(engine.fault(stamp()))

    /** Logs a point and returns its Outcome flags, or null when it was refused. */
    fun point(winner: Int, ending: Int = Ending.NONE, outSide: Int = OutSide.UNKNOWN): Int? =
        logged(engine.point(winner, ending, stamp(), outSide))

    fun undo(): Boolean = corrected(engine.undo())

    fun undoGame(): Boolean = corrected(ScoreFixer(engine).undoGame())

    fun awardGame(player: Int): Int? = logged(ScoreFixer(engine).awardGame(player, stamp()))

    fun pause() {
        recorder.clock.pause()
        save()
    }

    fun resume() {
        recorder.clock.resume()
        save()
    }

    fun snapshot(tags: MatchTags): Snapshot =
        Snapshot.of(Snapshot.KIND_MATCH, recorder.record(), MatchPart.of(SetupWord.of(setup, tags), engine.entries, setBounds()))

    /** The match as a health app stores it, with one lap per set. */
    fun workout(tags: MatchTags): Workout? =
        WorkoutFactory.match(recorder.record(), ScoreText.of(engine.state), tags, setBounds())

    fun stored(): StoredMatch = StoredMatch(setup, engine.entries, setEnds.toList(), recorder.stored())

    fun save() = store.save(stored())

    private fun stamp(): EntryStamp =
        EntryStamp(recorder.clock.timerSeconds(), recorder.clock.elapsedSeconds(), recorder.heartRate)

    private fun logged(isLogged: Boolean): Int? {
        if (!isLogged) {
            return null
        }
        if (Outcome.has(engine.lastOutcome, Outcome.SET)) {
            setEnds.add(recorder.motionStamp())
        }
        save()
        return engine.lastOutcome
    }

    private fun corrected(isChanged: Boolean): Boolean {
        val keep = engine.state.finishedSets.size + 1
        setEnds.subList(minOf(keep, setEnds.size), setEnds.size).clear()
        save()
        return isChanged
    }

    private fun setBounds(): List<MotionStamp> = setEnds + listOfNotNull(openSetEnd())

    /** The end of a set that has started and not closed, for its steps and meters. A finished match has none. */
    private fun openSetEnd(): MotionStamp? {
        val state = engine.state
        val hasStarted = state.games(0) + state.games(1) + state.points(0) + state.points(1) > 0
        return if (hasStarted) recorder.motionStamp() else null
    }
}
