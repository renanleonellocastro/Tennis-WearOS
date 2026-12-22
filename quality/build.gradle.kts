// The code rules gate of docs/QUALITY.md: short functions and one class per file named after it.
plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kover)
    application
}

kotlin {
    jvmToolchain(17)
}

application {
    mainClass.set("io.github.renanleonellocastro.tennis.quality.MainKt")
}

dependencies {
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform.launcher)
}

tasks.test {
    useJUnitPlatform()
}

tasks.named<JavaExec>("run") {
    workingDir = rootProject.projectDir
    args("core/src/main/kotlin", "app/src/main/kotlin", "phone/src/main/kotlin", "quality/src/main/kotlin")
}

kover {
    reports {
        filters {
            excludes {
                // The process entry point only exits with the result of QualityGate.run.
                classes("io.github.renanleonellocastro.tennis.quality.MainKt")
            }
        }
        verify {
            rule("Every line and branch of the gate is covered") {
                bound {
                    minValue = 100
                    coverageUnits = kotlinx.kover.gradle.plugin.dsl.CoverageUnit.LINE
                }
                bound {
                    minValue = 100
                    coverageUnits = kotlinx.kover.gradle.plugin.dsl.CoverageUnit.BRANCH
                }
            }
        }
    }
}
