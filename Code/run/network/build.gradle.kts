plugins {
    alias(libs.plugins.runora.android.library)
}

android {
    namespace = "com.istudio.runora.run.network"
}

dependencies {
    implementation(projects.core.domain)
    implementation(projects.core.data)
}
