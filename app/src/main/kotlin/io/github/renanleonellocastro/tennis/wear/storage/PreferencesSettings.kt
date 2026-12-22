package io.github.renanleonellocastro.tennis.wear.storage

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import io.github.renanleonellocastro.tennis.core.app.SettingsStore
import io.github.renanleonellocastro.tennis.core.model.MatchKind
import io.github.renanleonellocastro.tennis.core.model.MatchSetup
import io.github.renanleonellocastro.tennis.core.model.MatchTags
import io.github.renanleonellocastro.tennis.core.model.Player
import io.github.renanleonellocastro.tennis.core.model.Surface

/** The last setup, tags, report link and workout link, kept by name so a new app version still reads them. */
class PreferencesSettings(context: Context) : SettingsStore {
    private val preferences = context.getSharedPreferences(FILE, Context.MODE_PRIVATE)
    private val defaults = MatchSetup()

    override var setup: MatchSetup
        get() = MatchSetup(
            format = enumOr(FORMAT, defaults.format),
            isNoAdvantage = preferences.getBoolean(NO_ADVANTAGE, defaults.isNoAdvantage),
            isDetailed = preferences.getBoolean(DETAILED, defaults.isDetailed),
            firstServer = preferences.getInt(FIRST_SERVER, Player.ME),
            usesGps = preferences.getBoolean(GPS, defaults.usesGps),
        )
        set(value) = edit { putSetup(value) }

    override var tags: MatchTags
        get() = MatchTags(enumOr(SURFACE, Surface.NOT_SET), enumOr(KIND, MatchKind.NOT_SET))
        set(value) = edit { putString(SURFACE, value.surface.name).putString(KIND, value.kind.name) }

    override var lastLink: String?
        get() = preferences.getString(LAST_LINK, null)
        set(value) = edit { putString(LAST_LINK, value) }

    override var lastWorkout: String?
        get() = preferences.getString(LAST_WORKOUT, null)
        set(value) = edit { putString(LAST_WORKOUT, value) }

    private inline fun <reified T : Enum<T>> enumOr(key: String, fallback: T): T =
        enumValues<T>().firstOrNull { it.name == preferences.getString(key, null) } ?: fallback

    private fun SharedPreferences.Editor.putSetup(value: MatchSetup): SharedPreferences.Editor =
        putString(FORMAT, value.format.name).putBoolean(NO_ADVANTAGE, value.isNoAdvantage)
            .putBoolean(DETAILED, value.isDetailed).putInt(FIRST_SERVER, value.firstServer).putBoolean(GPS, value.usesGps)

    private fun edit(change: SharedPreferences.Editor.() -> SharedPreferences.Editor) = preferences.edit { change() }

    private companion object {
        const val FILE = "settings"
        const val FORMAT = "format"
        const val NO_ADVANTAGE = "no_advantage"
        const val DETAILED = "detailed"
        const val FIRST_SERVER = "first_server"
        const val GPS = "gps"
        const val SURFACE = "surface"
        const val KIND = "kind"
        const val LAST_LINK = "last_link"
        const val LAST_WORKOUT = "last_workout"
    }
}
