plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.tvandroidstore"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.tvandroidstore"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    // Universal APK: compatible with 32-bit ARM STBs and 64-bit ARM devices.
    // This app itself has no native libraries, but keeping the ABI configuration
    // explicit makes the intended device support clear.
    ndk {
        abiFilters += listOf("armeabi-v7a", "arm64-v8a")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}
