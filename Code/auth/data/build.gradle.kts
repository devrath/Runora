plugins {
    alias(libs.plugins.runora.android.library)
    alias(libs.plugins.runora.jvm.ktor)
}

android {
    namespace = "com.istudio.runora.auth.data"
}

dependencies {
    implementation(libs.bundles.koin)

    implementation(projects.auth.domain)
    implementation(projects.core.domain)
    implementation(projects.core.data)
}
