plugins {
    alias(libs.plugins.convention.cmp.library)
}

compose.resources {
    publicResClass = true
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.core.domain)
            implementation(libs.compose.components.resources)
            implementation(libs.jetbrains.lifecycle.compose)
        }
    }
}
