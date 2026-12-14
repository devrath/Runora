plugins {
    alias(libs.plugins.runora.android.library)
    alias(libs.plugins.runora.jvm.ktor)
}

android {
    namespace = "com.istudio.runora.core.data"
}

dependencies {
    implementation(libs.timber)
    implementation(libs.bundles.koin)

    implementation(projects.core.domain)
    implementation(projects.core.database)
}
