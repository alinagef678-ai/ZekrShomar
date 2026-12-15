plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "ir.zekrshomar.app"
    compileSdk = 35
    defaultConfig {
        applicationId = "ir.zekrshomar.app"
        minSdk = 26
        targetSdk = 35
        versionCode = 2
        versionName = "1.1.0"
    }
}
