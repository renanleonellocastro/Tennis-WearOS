package io.github.renanleonellocastro.tennis.core.session

import kotlinx.serialization.json.Json

/** The stored match as text, so any key value storage can keep it. */
object StoredMatchCodec {
    private val json = Json { ignoreUnknownKeys = true }

    fun encode(match: StoredMatch): String = json.encodeToString(StoredMatchRecord.serializer(), StoredMatchMapper.toRecord(match))

    /**
     * The match of a text, or null for a damaged one: a damaged match is dropped, never guessed.
     * A text that is not a record fails with a SerializationException, an IllegalArgumentException.
     */
    fun decode(text: String): StoredMatch? = try {
        StoredMatchMapper.fromRecord(json.decodeFromString(StoredMatchRecord.serializer(), text))
    } catch (error: IllegalArgumentException) {
        null
    } catch (error: IndexOutOfBoundsException) {
        null
    }
}
