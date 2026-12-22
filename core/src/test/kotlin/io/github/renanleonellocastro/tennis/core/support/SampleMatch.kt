package io.github.renanleonellocastro.tennis.core.support

import io.github.renanleonellocastro.tennis.core.model.Ending
import io.github.renanleonellocastro.tennis.core.model.MatchFormat
import io.github.renanleonellocastro.tennis.core.model.MatchSetup
import io.github.renanleonellocastro.tennis.core.model.OutSide
import io.github.renanleonellocastro.tennis.core.model.Player
import io.github.renanleonellocastro.tennis.core.session.ExerciseReading
import io.github.renanleonellocastro.tennis.core.session.MatchSession
import io.github.renanleonellocastro.tennis.core.session.SessionFactory

/**
 * A detailed one set match played through a session, won 6-2 by the watch
 * owner, with heart rate, movement and a GPS track that runs along a court.
 */
object SampleMatch {
    const val GAMES = 8
    const val SCORE = "6-2"
    private const val LATITUDE = -23.5505
    private const val LONGITUDE = -46.6333
    private const val DEGREES_PER_METER = 1.0 / 111_000

    fun play(time: FakeTime = FakeTime(), store: MemoryStore = MemoryStore()): MatchSession {
        val session = SessionFactory(time, store).newMatch(MatchSetup(MatchFormat.ONE_SET, isDetailed = true))
        repeat(GAMES) { game -> playGame(session, time, game) }
        return session
    }

    private fun playGame(session: MatchSession, time: FakeTime, game: Int) {
        val winner = if (game % 3 == 2) Player.OPPONENT else Player.ME
        repeat(4) { point ->
            time.advanceSeconds(20)
            session.recorder.onReading(reading(game * 4 + point))
            logPoint(session, winner, point, game)
        }
    }

    private fun logPoint(session: MatchSession, winner: Int, point: Int, game: Int) {
        when (point) {
            0 -> session.point(winner, Ending.ERROR_OUT, OutSide.CHOICES[game % OutSide.CHOICES.size])
            1 -> session.point(winner, Ending.ERROR_NET)
            2 -> session.fault().also { session.point(winner, Ending.WINNER) }
            else -> session.point(winner)
        }
    }

    private fun reading(step: Int) = ExerciseReading(
        heartRate = 120 + step % 30,
        calories = step * 3,
        steps = step * 25,
        distanceMeters = step * 12,
        latitude = LATITUDE + (step % 8) * 1.5 * DEGREES_PER_METER,
        longitude = LONGITUDE + (step % 5) * 0.8 * DEGREES_PER_METER,
    )
}
