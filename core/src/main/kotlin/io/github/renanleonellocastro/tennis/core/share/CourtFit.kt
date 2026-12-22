package io.github.renanleonellocastro.tennis.core.share

import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin

/**
 * Fits a GPS track to a tennis court without calibration, as the viewer does
 * (court_fit.js): the direction of most spread is the length of the court, the
 * median across is the center line and the start of the track is the near end.
 */
object CourtFit {
    private const val EARTH_RADIUS_M = 6_371_000.0
    private const val LOW_PERCENTILE = 0.05
    private const val HIGH_PERCENTILE = 0.95

    fun fit(track: List<GpsSample>): List<CourtPoint> {
        val local = toLocalMeters(track)
        return startAtBottom(centered(rotate(local, principalAngle(local))))
    }

    /** Meters east and north of the middle of the track (flat earth, fine at court size). */
    private fun toLocalMeters(track: List<GpsSample>): List<CourtPoint> {
        val latitudes = track.map { Math.toRadians(it.latitude) }
        val longitudes = track.map { Math.toRadians(it.longitude) }
        val middleLatitude = latitudes.average()
        val middleLongitude = longitudes.average()
        val eastScale = EARTH_RADIUS_M * cos(middleLatitude)
        return latitudes.indices.map { index ->
            CourtPoint((longitudes[index] - middleLongitude) * eastScale, (latitudes[index] - middleLatitude) * EARTH_RADIUS_M)
        }
    }

    private fun principalAngle(points: List<CourtPoint>): Double {
        val meanX = points.map { it.across }.average()
        val meanY = points.map { it.along }.average()
        val spreadX = points.sumOf { (it.across - meanX) * (it.across - meanX) }
        val spreadY = points.sumOf { (it.along - meanY) * (it.along - meanY) }
        val spreadXY = points.sumOf { (it.across - meanX) * (it.along - meanY) }
        return HALF * atan2(2 * spreadXY, spreadX - spreadY)
    }

    /** Turns the points so the direction of the angle becomes the second coordinate. */
    private fun rotate(points: List<CourtPoint>, angle: Double): List<CourtPoint> {
        val cosine = cos(angle)
        val sine = sin(angle)
        return points.map { CourtPoint(it.across * sine - it.along * cosine, it.across * cosine + it.along * sine) }
    }

    private fun centered(points: List<CourtPoint>): List<CourtPoint> {
        val centerAcross = median(points.map { it.across })
        val along = points.map { it.along }
        val centerAlong = (percentile(along, LOW_PERCENTILE) + percentile(along, HIGH_PERCENTILE)) / 2
        return points.map { CourtPoint(it.across - centerAcross, it.along - centerAlong) }
    }

    private fun startAtBottom(points: List<CourtPoint>): List<CourtPoint> =
        if (points[0].along <= 0) points else points.map { CourtPoint(-it.across, -it.along) }

    private fun percentile(values: List<Double>, fraction: Double): Double =
        values.sorted()[HalfEven.round(fraction * (values.size - 1))]

    private fun median(values: List<Double>): Double {
        val ordered = values.sorted()
        val middle = ordered.size / 2
        return if (ordered.size % 2 == 1) ordered[middle] else (ordered[middle - 1] + ordered[middle]) / 2
    }

    private const val HALF = 0.5
}
