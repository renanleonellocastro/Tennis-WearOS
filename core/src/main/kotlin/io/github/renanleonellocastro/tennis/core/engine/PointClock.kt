package io.github.renanleonellocastro.tennis.core.engine

/** The times of a match on the match clock: games, points and the heart rate of the deciding points. */
class PointClock {
    private var pointCount = 0
    private var firstPointTime = 0
    private var lastPointTime = 0
    private var gameStart = 0
    private var heartRateSum = 0
    private var heartRateSamples = 0

    var gameCount: Int = 0
        private set
    private var gameSeconds = 0
    var longestGameSeconds: Int = 0
        private set

    fun notePoint(time: Int) {
        if (pointCount == 0) {
            firstPointTime = time
        }
        lastPointTime = time
        pointCount += 1
    }

    fun closeGame(time: Int) {
        val seconds = time - gameStart
        gameStart = time
        gameCount += 1
        gameSeconds += seconds
        longestGameSeconds = maxOf(longestGameSeconds, seconds)
    }

    fun addDecidingHeartRate(heartRate: Int) {
        heartRateSum += heartRate
        heartRateSamples += 1
    }

    /** Rounded average of the finished games, tie breaks included; zero before the first one closes. */
    fun averageGameSeconds(): Int = if (gameCount == 0) 0 else (gameSeconds + gameCount / 2) / gameCount

    /** Zero until two points were played. */
    fun averageSecondsBetweenPoints(): Double =
        if (pointCount < 2) 0.0 else (lastPointTime - firstPointTime).toDouble() / (pointCount - 1)

    /** Average over the break, set and match points that carried a heart rate; null when none did. */
    fun averageDecidingHeartRate(): Int? =
        if (heartRateSamples == 0) null else (heartRateSum + heartRateSamples / 2) / heartRateSamples
}
