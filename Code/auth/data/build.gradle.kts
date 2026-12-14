plugins {
    alias(libs.plugins.runora.android.library)
}

android {
    namespace = "com.istudio.runora.auth.data"
}

dependencies {
    implementation(projects.auth.domain)
    implementation(projects.core.domain)
    implementation(projects.core.data)

    implementation(libs.bundles.koin)
}
