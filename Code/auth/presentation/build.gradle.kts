plugins {
    alias(libs.plugins.runora.android.library)
}

android {
    namespace = "com.istudio.runora.auth.presentation"
}

dependencies {
    implementation(projects.auth.domain)
    implementation(projects.core.domain)
}
