plugins {
    alias(libs.plugins.runora.android.library)
    alias(libs.plugins.runora.android.compose)
}

android {
    namespace = "com.istudio.runora.run.location"
}

dependencies {
    implementation(libs.androidx.core.ktx)

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.material3)

    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.google.android.gms.play.services.location)

    implementation(projects.core.domain)
    implementation(projects.run.domain)

    implementation(libs.bundles.koin)
}
