plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "ir.acharehyar"
    compileSdk = 35
    defaultConfig {
        applicationId = "ir.acharehyar"
        minSdk = 23
        targetSdk = 28
        versionCode = 1
        versionName = "0.1"
    }
}
