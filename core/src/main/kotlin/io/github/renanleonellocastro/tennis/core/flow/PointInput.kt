package io.github.renanleonellocastro.tennis.core.flow

import io.github.renanleonellocastro.tennis.core.model.Ending
import io.github.renanleonellocastro.tennis.core.model.Player
import io.github.renanleonellocastro.tennis.core.session.MatchSession

/**
 * The steps of logging a point. Simple mode logs at once; detailed mode asks
 * how the point ended and, for a ball out, where it went. Each logging call
 * returns the Outcome flags, or null when nothing was logged.
 */
class PointInput(private val session: MatchSession) {
    var step: PointStep = PointStep.Idle
        private set

    fun pointFor(winner: Int): Int? {
        if (!session.setup.isDetailed) {
            return session.point(winner)
        }
        step = howItEndedFor(winner)
        return null
    }

    fun chooseEnding(ending: Int): Int? {
        val winner = (step as PointStep.HowItEnded).winner
        if (ending == Ending.ERROR_OUT) {
            step = PointStep.WhereOut(winner, Player.opponentOf(winner))
            return null
        }
        return logged(session.point(winner, ending))
    }

    fun chooseOutSide(side: Int): Int? = logged(session.point((step as PointStep.WhereOut).winner, Ending.ERROR_OUT, side))

    /** One step back: from where the ball went to how the point ended, and from there to no point at all. */
    fun back() {
        val current = step
        step = if (current is PointStep.WhereOut) howItEndedFor(current.winner) else PointStep.Idle
    }

    private fun logged(outcome: Int?): Int? = outcome.also { step = PointStep.Idle }

    private fun howItEndedFor(winner: Int): PointStep = PointStep.HowItEnded(winner, endingsFor(winner))

    /** An ace is offered only when the winner of the point served. Out first: it is the most common ending. */
    private fun endingsFor(winner: Int): List<Int> {
        val all = listOf(Ending.ERROR_OUT, Ending.ERROR_NET, Ending.WINNER, Ending.ACE)
        return if (winner == session.engine.state.server) all else all.dropLast(1)
    }
}
