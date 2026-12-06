import com.android.build.api.dsl.ApplicationExtension
import com.istudio.runora.convention.ExtensionType
import com.istudio.runora.convention.configureBuildTypes
import com.istudio.runora.convention.configureKotlinAndroid
import com.istudio.runora.convention.intVersion
import com.istudio.runora.convention.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

class AndroidApplicationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("com.android.application")

            extensions.configure<ApplicationExtension> {
                configureKotlinAndroid(this)
                configureBuildTypes(this, ExtensionType.APPLICATION)

                defaultConfig {
                    targetSdk = libs.intVersion("projectTargetSdkVersion")
                }
            }
        }
    }
}
