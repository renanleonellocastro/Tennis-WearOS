package io.github.renanleonellocastro.tennis.core.share

import java.io.ByteArrayOutputStream
import java.util.Base64
import java.util.zip.Deflater
import java.util.zip.DeflaterOutputStream
import java.util.zip.InflaterInputStream
import java.util.zip.Inflater

/** Text compressed with raw deflate and written in base64url without padding, the packing of every link. */
object RawDeflate {
    fun pack(text: String): String = Base64.getUrlEncoder().withoutPadding().encodeToString(deflate(text.toByteArray(Charsets.UTF_8)))

    fun unpack(packed: String): String {
        val bytes = Base64.getUrlDecoder().decode(packed)
        return InflaterInputStream(bytes.inputStream(), Inflater(true)).use { it.readBytes() }.toString(Charsets.UTF_8)
    }

    private fun deflate(bytes: ByteArray): ByteArray {
        val out = ByteArrayOutputStream()
        DeflaterOutputStream(out, Deflater(Deflater.DEFAULT_COMPRESSION, true)).use { it.write(bytes) }
        return out.toByteArray()
    }
}
