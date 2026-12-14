plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "lt.luckyshot.aim"
    compileSdk = 35
    defaultConfig {
        applicationId = "lt.luckyshot.aim"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "0.1"
    }
}
