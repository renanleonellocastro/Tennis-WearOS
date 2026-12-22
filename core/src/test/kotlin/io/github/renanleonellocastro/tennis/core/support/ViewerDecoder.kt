package io.github.renanleonellocastro.tennis.core.support

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonObject
import java.util.concurrent.TimeUnit

/** Runs tests/viewer/decode.mjs: the share link read by the web viewer's own JavaScript, through Node. */
object ViewerDecoder {
    private const val TIMEOUT_SECONDS = 60L

    fun decode(fragment: String): JsonObject {
        val command = listOf("node", System.getProperty("viewer.contract"), System.getProperty("viewer.checkout"), fragment)
        val process = ProcessBuilder(command).redirectErrorStream(true).start()
        val output = process.inputStream.bufferedReader().readText()
        check(process.waitFor(TIMEOUT_SECONDS, TimeUnit.SECONDS) && process.exitValue() == 0) { output }
        return Json.parseToJsonElement(output.trim()).jsonObject
    }
}
