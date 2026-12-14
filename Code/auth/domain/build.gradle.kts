plugins {
    alias(libs.plugins.runora.jvm.library)
}

dependencies {
    implementation(projects.core.domain)
}