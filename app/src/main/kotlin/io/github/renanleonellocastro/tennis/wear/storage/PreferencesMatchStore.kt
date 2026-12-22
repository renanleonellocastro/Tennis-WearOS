package io.github.renanleonellocastro.tennis.wear.storage

import android.content.Context
import androidx.core.content.edit
import io.github.renanleonellocastro.tennis.core.session.MatchSession
import io.github.renanleonellocastro.tennis.core.session.MatchStore
import io.github.renanleonellocastro.tennis.core.session.StoredMatch
import io.github.renanleonellocastro.tennis.core.session.StoredMatchCodec

/** Keeps the match in progress on the watch, so it survives the app being closed (see [MatchSession]). */
class PreferencesMatchStore(context: Context) : MatchStore {
    private val preferences = context.getSharedPreferences(FILE, Context.MODE_PRIVATE)

    override fun save(match: StoredMatch) {
        preferences.edit { putString(KEY, StoredMatchCodec.encode(match)) }
    }

    override fun load(): StoredMatch? = preferences.getString(KEY, null)?.let(StoredMatchCodec::decode)

    override fun clear() {
        preferences.edit { remove(KEY) }
    }

    private companion object {
        const val FILE = "match"
        const val KEY = "in_progress"
    }
}
