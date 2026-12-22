package io.github.renanleonellocastro.tennis.core.support

import io.github.renanleonellocastro.tennis.core.engine.EntryStamp
import io.github.renanleonellocastro.tennis.core.engine.MatchEngine
import io.github.renanleonellocastro.tennis.core.engine.MatchState
import io.github.renanleonellocastro.tennis.core.model.Ending
import io.github.renanleonellocastro.tennis.core.model.MatchConfig
import io.github.renanleonellocastro.tennis.core.model.MatchFormat
import io.github.renanleonellocastro.tennis.core.model.Player

/** Scripted play for the tests: points as letters, M for me and O for the opponent, F for a fault. */
object Play {
    val STAMP = EntryStamp(matchSeconds = 10, activitySeconds = 12, heartRate = 120)

    fun config(format: MatchFormat = MatchFormat.BEST_OF_3, noAd: Boolean = false, first: Int = Player.ME) =
        MatchConfig(format, noAd, first)

    fun engine(script: String, config: MatchConfig = config()): MatchEngine =
        MatchEngine(config).also { play(it, script) }

    fun play(engine: MatchEngine, script: String) {
        script.filter { !it.isWhitespace() }.forEach { letter ->
            when (letter) {
                'M' -> engine.point(Player.ME, Ending.NONE, STAMP)
                'O' -> engine.point(Player.OPPONENT, Ending.NONE, STAMP)
                else -> engine.fault(STAMP)
            }
        }
    }

    fun state(script: String, config: MatchConfig = config()): MatchState = engine(script, config).state

    /** A game won to love by one player. */
    fun game(winner: Char): String = winner.toString().repeat(4)

    fun games(winner: Char, count: Int): String = game(winner).repeat(count)
}
