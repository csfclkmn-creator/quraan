plugins {
    id("com.android.application")
}

android {
    namespace = "dev.tilawa.webapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "dev.tilawa.webapp"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            // A sideloadable build, not a store release.
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        buildConfig = false
    }
}
