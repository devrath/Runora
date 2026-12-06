package com.istudio.runora.convention

import com.android.build.api.dsl.CommonExtension
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

/**
 * Only centralizes the pieces every Compose module in this project configures identically
 * (the compiler plugin, buildFeatures.compose, and the four core ui/tooling artifacts).
 * The Compose BOM and material3 are left to each module: core.presentation.designsystem
 * exposes both as `api` so they reach its consumers, everyone else takes them as
 * `implementation`/declines material3 entirely - a distinction this plugin must not erase.
 */
internal fun Project.configureAndroidCompose(extension: CommonExtension) {
    pluginManager.apply("org.jetbrains.kotlin.plugin.compose")

    extension.buildFeatures.compose = true

    dependencies {
        add("implementation", libs.findLibrary("androidx-compose-ui").get())
        add("implementation", libs.findLibrary("androidx-compose-ui-graphics").get())
        add("implementation", libs.findLibrary("androidx-compose-ui-tooling-preview").get())
        add("debugImplementation", libs.findLibrary("androidx-compose-ui-tooling").get())
    }
}
