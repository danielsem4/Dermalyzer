plugins {
    alias(libs.plugins.convention.cmp.feature)
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.core.domain)
            implementation(projects.feature.home.domain)
            implementation(projects.feature.home.data)
            implementation(libs.compose.material.icons.extended)
        }
    }
}
