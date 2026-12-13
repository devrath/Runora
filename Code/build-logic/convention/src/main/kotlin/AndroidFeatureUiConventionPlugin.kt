import com.istudio.runora.convention.addUiLayerDependencies
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

/**
 * Convention for feature presentation modules: an Android library with Compose enabled,
 * plus the shared UI-layer dependencies. Apply this alone - it brings in
 * runora.android.library and runora.android.compose itself.
 */
class AndroidFeatureUiConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("runora.android.library")
            pluginManager.apply("runora.android.compose")

            dependencies {
                addUiLayerDependencies(target)
            }
        }
    }
}
