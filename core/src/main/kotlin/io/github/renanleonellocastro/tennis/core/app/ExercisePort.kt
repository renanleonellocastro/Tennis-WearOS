package io.github.renanleonellocastro.tennis.core.app

/** The exercise of the watch (heart rate, calories, steps, distance and GPS), recorded while a session runs. */
interface ExercisePort {
    fun start(usesGps: Boolean)

    fun pause()

    fun resume()

    fun end()
}
