package io.github.renanleonellocastro.tennis.quality

import kotlin.system.exitProcess

/** The process entry point: checks the folders and exits with the result. */
fun main(folders: Array<String>) {
    exitProcess(QualityGate.STANDARD.run(folders.toList(), ::println))
}
