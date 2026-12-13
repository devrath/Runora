package com.istudio.runora.convention

import org.gradle.api.Project
import org.gradle.kotlin.dsl.DependencyHandlerScope
import org.gradle.kotlin.dsl.project

/**
 * Dependencies every feature presentation module (auth:presentation, run:presentation, ...) needs:
 * the shared core UI modules, Koin for Compose, and the Compose bundles.
 */
fun DependencyHandlerScope.addUiLayerDependencies(project: Project) {
    "implementation"(project(":core:presentation:ui"))
    "implementation"(project(":core:presentation:designsystem"))

    "implementation"(platform(project.libs.findLibrary("androidx-compose-bom").get()))
    "implementation"(project.libs.findBundle("koin-compose").get())
    "implementation"(project.libs.findBundle("compose").get())
    "debugImplementation"(project.libs.findBundle("compose-debug").get())

    "androidTestImplementation"(platform(project.libs.findLibrary("androidx-compose-bom").get()))
    "androidTestImplementation"(project.libs.findLibrary("androidx-compose-ui-test-junit4").get())
}
