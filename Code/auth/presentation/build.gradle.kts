plugins {
    alias(libs.plugins.runora.android.feature.ui)
}

android {
    namespace = "com.istudio.runora.auth.presentation"
}

dependencies {
    implementation(projects.auth.domain)
    implementation(projects.core.domain)
    implementation(libs.bundles.koin)
}
