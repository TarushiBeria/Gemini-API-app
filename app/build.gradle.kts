import java.util.Properties

// Read local.properties
val localProperties = Properties()
val localPropertiesFile = rootProject.file("local.properties") // Reference from root project
if (localPropertiesFile.exists() && localPropertiesFile.isFile) {
    localPropertiesFile.inputStream().use { input ->
        localProperties.load(input)
    }
} else {
    println("Warning: local.properties file not found. API key will not be set.")
}

plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.c179.tarushi_beria"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.c179.tarushi_beria"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        // Retrieve the API key from local.properties and expose it as a BuildConfig field
        // Use a default empty string if the key is not found to avoid build errors,
        // but your app will need the key to function with the Gemini API.
        val apiKey = localProperties.getProperty("GEMINI_API_KEY", "")
        if (apiKey.isEmpty()) {
            println("Warning: GEMINI_API_KEY not found in local.properties. The app might not work correctly.")
        }
        buildConfigField("String", "GEMINI_API_KEY", "\" AIzaSyDLs7wyGC1RRvZ6BzbsP6aelF -Gnou_hMA\"")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
//    kotlinOptions {
//        jvmTarget = "1.8"
//    }
    buildFeatures {
        buildConfig = true // Ensure BuildConfig generation is enabled
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

//    access the api key
    implementation("com.google.ai.client.generativeai:generativeai:0.3.0")
}