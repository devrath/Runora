package com.istudio.runora.convention

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.BuildType
import com.android.build.api.dsl.CommonExtension
import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.Project
import org.gradle.kotlin.dsl.getByName
import java.util.Properties

private const val BASE_URL = "https://runique.pl-coding.com:8080"

/**
 * The only module that actually reads BuildConfig.BASE_URL today is core.data (see
 * HttpClientExt.kt), and nothing yet reads API_KEY - but this mirrors the reference's design of
 * wiring both fields through every Android module's BuildConfig via the shared convention, not a
 * one-off in a single module's build.gradle.kts, so any future module can start reading them for
 * free.
 */
private fun Project.readApiKey(): String {
    val localProperties = Properties()
    val localPropertiesFile = rootProject.file("local.properties")
    if (localPropertiesFile.exists()) {
        localPropertiesFile.inputStream().use { localProperties.load(it) }
    }
    return localProperties.getProperty("API_KEY") ?: ""
}

private fun BuildType.configureDebugBuildType(apiKey: String) {
    buildConfigField("String", "API_KEY", "\"$apiKey\"")
    buildConfigField("String", "BASE_URL", "\"$BASE_URL\"")
}

private fun BuildType.configureReleaseBuildType(apiKey: String) {
    buildConfigField("String", "API_KEY", "\"$apiKey\"")
    buildConfigField("String", "BASE_URL", "\"$BASE_URL\"")
}

internal fun Project.configureBuildTypes(
    extension: CommonExtension,
    extensionType: ExtensionType,
) {
    extension.buildFeatures.buildConfig = true
    val apiKey = readApiKey()

    when (extensionType) {
        ExtensionType.APPLICATION -> {
            val applicationExtension = extension as ApplicationExtension
            applicationExtension.buildTypes.getByName("debug") {
                configureDebugBuildType(apiKey)
            }
            applicationExtension.buildTypes.getByName("release") {
                configureReleaseBuildType(apiKey)

                // AGP 9's replacement for the reference's isMinifyEnabled + proguardFiles(...):
                // ApplicationBuildType.optimization is the only non-deprecated R8 switch left, and
                // the project has no proguard-rules.pro files anywhere for the old API to point at.
                // optimization.enable is documented as a no-op outside application modules, so
                // this stays APPLICATION-only rather than also being set (uselessly) on libraries.
                optimization {
                    enable = true
                    packageScope.set(setOf("androidx.**", "kotlin.**", "kotlinx.**"))
                }
            }
        }

        ExtensionType.LIBRARY -> {
            val libraryExtension = extension as LibraryExtension
            libraryExtension.buildTypes.getByName("debug") {
                configureDebugBuildType(apiKey)
            }
            libraryExtension.buildTypes.getByName("release") {
                configureReleaseBuildType(apiKey)
            }
        }
    }
}
