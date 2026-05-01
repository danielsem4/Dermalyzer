plugins {
    alias(libs.plugins.convention.cmp.feature)
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.core.domain)
            implementation(projects.feature.auth.domain)
            implementation(projects.feature.auth.data)
            implementation(libs.compose.material.icons.extended)

        }
    }
}
