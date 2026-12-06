plugins {
    alias(libs.plugins.runora.android.library)
    alias(libs.plugins.runora.android.compose)
}

android {
    namespace = "com.istudio.runora.run.presentation"
}

dependencies {
    implementation(libs.coil.compose)
    implementation(libs.google.maps.android.compose)
    implementation(libs.androidx.activity.compose)
    implementation(libs.timber)

    implementation(projects.core.domain)
    implementation(projects.run.domain)
}
