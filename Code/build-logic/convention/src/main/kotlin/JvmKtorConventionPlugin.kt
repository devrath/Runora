import com.istudio.runora.convention.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

/**
 * Adds the Ktor client stack to whatever module applies it (core.data, currently). Despite the
 * name - kept to match the convention this mirrors - it only needs kotlinx.serialization, not a
 * standalone Kotlin/JVM target, so it has no opinion on whether the host module is an Android or
 * a plain JVM module.
 */
class JvmKtorConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("org.jetbrains.kotlin.plugin.serialization")

            dependencies {
                add("implementation", libs.findLibrary("ktor-client-core").get())
                add("implementation", libs.findLibrary("ktor-client-cio").get())
                add("implementation", libs.findLibrary("ktor-client-auth").get())
                add("implementation", libs.findLibrary("ktor-client-logging").get())
                add("implementation", libs.findLibrary("ktor-client-content-negotiation").get())
                add("implementation", libs.findLibrary("ktor-serialization-kotlinx-json").get())
                add("implementation", libs.findLibrary("kotlinx-serialization-json").get())
            }
        }
    }
}
