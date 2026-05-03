import org.dermalyzer.convention.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class CmpFeatureConventionPlugin : Plugin<Project> {

    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply("org.dermalyzer.convention.cmp.library")

                dependencies {
                    "commonMainImplementation"(project(":core:presentation"))
                    "commonMainImplementation"(project(":core:designsystem"))

                    "commonMainImplementation"(libs.findLibrary("compose-components-resources").get())

                    "commonMainImplementation"(platform(libs.findLibrary("koin-bom").get()))

                    "commonMainImplementation"(libs.findLibrary("koin-compose").get())
                    "commonMainImplementation"(libs.findLibrary("koin-compose-viewmodel").get())

                    "commonMainImplementation"(libs.findLibrary("compose-runtime").get())
                    "commonMainImplementation"(libs.findLibrary("jetbrains-lifecycle-viewmodel").get())
                    "commonMainImplementation"(libs.findLibrary("jetbrains-lifecycle-compose").get())
                    "commonMainImplementation"(libs.findLibrary("jetbrains-compose-navigation").get())

                    "androidMainImplementation"(libs.findLibrary("koin-android").get())
                    "androidMainImplementation"(libs.findLibrary("koin-androidx-compose").get())
                }
            }
        }
    }
}
