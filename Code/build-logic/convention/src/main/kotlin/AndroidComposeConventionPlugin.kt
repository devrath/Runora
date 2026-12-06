import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension
import com.istudio.runora.convention.configureAndroidCompose
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.findByType

/**
 * Applied on top of runora.android.application or runora.android.library (whichever one already
 * registered the Android extension), so it just looks up whichever CommonExtension subtype is
 * already there instead of applying its own base plugin.
 */
class AndroidComposeConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            val extension = extensions.findByType<ApplicationExtension>()
                ?: extensions.findByType<LibraryExtension>()
                ?: error("runora.android.compose must be applied after runora.android.application or runora.android.library")
            configureAndroidCompose(extension)
        }
    }
}
