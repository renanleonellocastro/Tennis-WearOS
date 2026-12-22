package io.github.renanleonellocastro.tennis.core.engine

import io.github.renanleonellocastro.tennis.core.model.MatchConfig
import io.github.renanleonellocastro.tennis.core.model.Player
import io.github.renanleonellocastro.tennis.core.model.PointEntry

/**
 * The score of a match, built by applying the log entries in order. It knows
 * the rules of tennis and nothing about the clock, the screen or storage.
 */
class MatchState(private val config: MatchConfig) {
    private val points = IntArray(Player.COUNT)
    private val games = IntArray(Player.COUNT)
    private val sets = IntArray(Player.COUNT)
    private val finished = mutableListOf<FinishedSet>()
    private var serviceTurn = 0
    private var endChanges = 0
    private val ruleBook = GameRuleBook(config)
    private var rules = ruleBook.rulesFor(games, sets)

    var isSecondServe: Boolean = false
        private set
    var isChangeOfEndsDue: Boolean = false
        private set
    var winner: Int = Player.NONE
        private set

    val isFinished: Boolean get() = winner != Player.NONE
    val isTieBreak: Boolean get() = rules.isTieBreak
    val finishedSets: List<FinishedSet> get() = finished.toList()
    val server: Int get() = config.serverAt(serviceTurn + tieBreakServeTurns())
    val receiver: Int get() = Player.opponentOf(server)
    val serveSide: ServeSide get() = if (pointsPlayed() % 2 == 0) ServeSide.DEUCE else ServeSide.AD

    /** Applies one log entry and returns its Outcome flags. */
    fun apply(entry: Int): Int {
        isChangeOfEndsDue = false
        if (PointEntry.isFault(entry) && !isSecondServe) {
            isSecondServe = true
            return Outcome.FAULT
        }
        return awardPoint(pointWinner(entry))
    }

    /** Who takes the point an entry ends. A fault ends a point only as a double fault, for the receiver. */
    fun pointWinner(entry: Int): Int = if (PointEntry.isFault(entry)) receiver else PointEntry.winner(entry)

    private fun awardPoint(player: Int): Int {
        isSecondServe = false
        points[player] += 1
        if (rules.isWonWith(points[player], lead(points, player))) {
            return Outcome.POINT or closeGame(player)
        }
        changeEndsEverySixTieBreakPoints()
        return Outcome.POINT
    }

    private fun closeGame(player: Int): Int {
        val isSetOver = wouldWinSet(player)
        games[player] += 1
        serviceTurn += 1
        changeEndsAfterOddGame()
        val outcome = if (isSetOver) Outcome.GAME or closeSet(player) else Outcome.GAME
        points.fill(0)
        rules = ruleBook.rulesFor(games, sets)
        return outcome
    }

    private fun closeSet(player: Int): Int {
        sets[player] += 1
        finished.add(FinishedSet(games.toList(), points.toList()))
        games.fill(0)
        if (sets[player] < config.format.setsToWin) {
            return Outcome.SET
        }
        winner = player
        isChangeOfEndsDue = false
        return Outcome.SET or Outcome.MATCH
    }

    private fun lead(pair: IntArray, player: Int): Int = pair[player] - pair[Player.opponentOf(player)]

    private fun pointsPlayed(): Int = points.sum()

    private fun wouldWinSet(player: Int): Boolean =
        isTieBreak || (games[player] + 1 >= config.format.gamesPerSet && lead(games, player) + 1 >= TWO_CLEAR)

    private fun changeEndsAfterOddGame() {
        if (games.sum() % 2 == 1) {
            changeEnds()
        }
    }

    private fun changeEndsEverySixTieBreakPoints() {
        if (isTieBreak && pointsPlayed() % TIE_BREAK_POINTS_PER_END == 0) {
            changeEnds()
        }
    }

    private fun changeEnds() {
        endChanges += 1
        isChangeOfEndsDue = true
    }

    fun endOf(player: Int): CourtEnd = if ((endChanges + player) % 2 == 0) CourtEnd.NEAR else CourtEnd.FAR

    /** Inside a tie break the serve passes after the first point and then after every two. */
    private fun tieBreakServeTurns(): Int = if (isTieBreak) (pointsPlayed() + 1) / 2 else 0

    /** Points of the game in progress as a plain count. */
    fun points(player: Int): Int = points[player]

    fun games(player: Int): Int = games[player]

    fun sets(player: Int): Int = sets[player]

    fun hasGamePoint(player: Int): Boolean =
        !isFinished && rules.isWonWith(points[player] + 1, lead(points, player) + 1)

    fun hasBreakPoint(player: Int): Boolean = !isTieBreak && player == receiver && hasGamePoint(player)

    fun hasSetPoint(player: Int): Boolean = hasGamePoint(player) && wouldWinSet(player)

    fun hasMatchPoint(player: Int): Boolean = hasSetPoint(player) && sets[player] + 1 >= config.format.setsToWin

    /** Games closed since the first point, over every set. */
    fun gamesPlayed(): Int = games.sum() + finished.sumOf { it.games.sum() }

    private companion object {
        const val TWO_CLEAR = 2
        const val TIE_BREAK_POINTS_PER_END = 6
    }
}
