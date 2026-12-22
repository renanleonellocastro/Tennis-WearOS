package io.github.renanleonellocastro.tennis.core.support

import java.util.Base64
import java.util.zip.Inflater

/** The JSON text inside a share fragment, read back on the JVM. */
object Inflate {
    fun text(fragment: String): String {
        val bytes = Base64.getUrlDecoder().decode(fragment.removePrefix("#r="))
        val inflater = Inflater(true).apply { setInput(bytes) }
        val out = ByteArray(1 shl 20)
        val size = inflater.inflate(out)
        return String(out, 0, size, Charsets.UTF_8)
    }
}
