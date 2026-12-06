// Top-level build file where you can add configuration options common to all sub-projects/modules.

// AGP 9+ builds Kotlin support into Android modules (the standalone org.jetbrains.kotlin.android
// plugin can no longer be applied; applying it conflicts with AGP's own built-in Kotlin support).
// This raises the Kotlin Gradle plugin version built-in Kotlin uses, to match
// libs.versions.toml's "kotlin" entry, instead of AGP's own (older) default.
// See https://developer.android.com/build/releases/agp-9-0-0-release-notes#runtime-dependency-on-kotlin-gradle-plugin
buildscript {
    dependencies {
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:${libs.versions.kotlin.get()}")
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.jetbrains.kotlin.jvm) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.room) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.androidDynamicFeature) apply false
    alias(libs.plugins.mapsplatform.secrets.plugin) apply false
}