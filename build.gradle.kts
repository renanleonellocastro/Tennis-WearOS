plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.kover) apply false
}

// The commit of the Tennis repository whose web viewer the share link must match.
val viewerCommit = "3ad40c1e75ae266b680d1309da55e416c01dc443"

tasks.register<Exec>("viewerCheckout") {
    description = "Fetches the web viewer at the pinned commit for the viewer contract test."
    commandLine("sh", "scripts/fetch-viewer.sh", viewerCommit, layout.buildDirectory.dir("viewer").get().asFile.path)
}
