
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.itworld.teaching"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.itworld.teaching"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
