plugins {
    alias(libs.plugins.runora.android.library)
}

android {
    namespace = "com.istudio.runora.core.database"
}

dependencies {
    implementation(libs.org.mongodb.bson)
    implementation(projects.core.domain)
}
