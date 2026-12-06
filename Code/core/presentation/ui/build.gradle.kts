plugins {
    alias(libs.plugins.runora.android.library)
    alias(libs.plugins.runora.android.compose)
}

android {
    namespace = "com.istudio.runora.core.presentation.ui"
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.compose.material3)

    implementation(projects.core.domain)
    implementation(projects.core.presentation.designsystem)
}
