package io.github.renanleonellocastro.tennis.core.share

/**
 * Writes values as JSON text exactly as JavaScript JSON.stringify writes them:
 * no spaces, keys in insertion order, whole numbers only, and the same escapes.
 * The share link must decode in the viewer to the very same text.
 */
object JsonText {
    fun of(value: Any?): String = StringBuilder().also { write(it, value) }.toString()

    private fun write(out: StringBuilder, value: Any?) {
        when (value) {
            null -> out.append("null")
            is Int, is Long -> out.append(value.toString())
            is Boolean -> out.append(value.toString())
            is String -> JsonString.write(out, value)
            is List<*> -> writeList(out, value)
            is Map<*, *> -> writeMap(out, value)
            else -> throw IllegalArgumentException("JSON cannot carry ${value::class.simpleName}")
        }
    }

    private fun writeList(out: StringBuilder, values: List<*>) {
        out.append('[')
        values.forEachIndexed { index, value ->
            if (index > 0) out.append(',')
            write(out, value)
        }
        out.append(']')
    }

    private fun writeMap(out: StringBuilder, values: Map<*, *>) {
        out.append('{')
        values.entries.forEachIndexed { index, (key, value) ->
            if (index > 0) out.append(',')
            JsonString.write(out, key as String)
            out.append(':')
            write(out, value)
        }
        out.append('}')
    }
}
