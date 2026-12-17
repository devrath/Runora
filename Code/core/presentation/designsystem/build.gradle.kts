plugins {
    alias(libs.plugins.runora.android.library)
    alias(libs.plugins.runora.android.compose)
}

android {
    namespace = "com.istudio.runora.core.presentation.designsystem"
}

dependencies {
    implementation(libs.androidx.core.ktx)
    api(platform(libs.androidx.compose.bom))
    api(libs.androidx.compose.material3)

    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    debugImplementation(libs.androidx.compose.ui.tooling)
}
