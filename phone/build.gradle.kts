// The phone companion: it receives a finished match or practice from the watch
// and saves it as an exercise in Health Connect, which lives on the phone.
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kover)
}

android {
    namespace = "io.github.renanleonellocastro.tennis.phone"
    compileSdk = 36

    defaultConfig {
        // The same id as the watch app, so both are one listing on Google Play.
        applicationId = "io.github.renanleonellocastro.tennis.wear"
        // Health Connect runs on Android 9 and newer.
        minSdk = 28
        targetSdk = 36
        versionCode = 1
        versionName = "1.0.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    testOptions {
        unitTests.isIncludeAndroidResources = true
    }

    lint {
        warningsAsErrors = true
        abortOnError = true
        // Versions are pinned on purpose; an upgrade is its own change, tested on the emulator.
        disable += setOf("GradleDependency", "AndroidGradlePluginVersion", "NewerVersionAvailable")
    }
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    implementation(project(":core"))
    implementation(libs.health.connect)
    implementation(libs.activity.ktx)
    implementation(libs.lifecycle.runtime.ktx)
    implementation(libs.kotlinx.coroutines.android)

    testImplementation(libs.junit4)
    testImplementation(libs.robolectric)
    testImplementation(libs.androidx.test.core)
    testImplementation(libs.androidx.test.ext.junit)

    androidTestImplementation(libs.androidx.test.runner)
    androidTestImplementation(libs.androidx.test.ext.junit)
    androidTestImplementation(libs.androidx.test.core)
}

kover {
    currentProject {
        createVariant("phone") {
            add("debug")
        }
    }
    reports {
        filters {
            excludes {
                // Generated code and the thin adapter that only a phone with
                // Health Connect can run; the emulator suite covers it.
                classes("*.BuildConfig", "*.R", "*.R\$*")
                packages("io.github.renanleonellocastro.tennis.phone.health")
            }
        }
        variant("phone") {
            verify {
                rule("Every line of the phone app is covered") {
                    bound {
                        minValue = 100
                        coverageUnits = kotlinx.kover.gradle.plugin.dsl.CoverageUnit.LINE
                    }
                }
            }
        }
    }
}
