package io.github.renanleonellocastro.tennis.core.app

import io.github.renanleonellocastro.tennis.core.session.MatchStore
import io.github.renanleonellocastro.tennis.core.session.SessionFactory

/** Everything the app reaches outside its own logic, handed in by the platform, with the version of the app. */
data class AppPorts(
    val exercise: ExercisePort,
    val haptics: HapticsPort,
    val phone: PhonePort,
    val settings: SettingsStore,
    val matchStore: MatchStore,
    val sessions: SessionFactory,
    val language: String,
    val gps: GpsPresence,
    val version: String,
)
