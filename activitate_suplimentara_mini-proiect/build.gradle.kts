import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
}

val proprietati = Properties().apply {
    val fisier = rootProject.file("local.properties")
    if (fisier.exists()) fisier.inputStream().use { load(it) }
}

android {
    namespace = "com.example.activitate_suplimentara_mini_proiect"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.activitate_suplimentara_mini_proiect"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        buildConfigField(
            "String",
            "SERPAPI_KEY",
            "\"${proprietati.getProperty("SERPAPI_KEY", "").trim()}\""
        )
    }

    buildFeatures {
        buildConfig = true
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
}

dependencies {
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.material)
    implementation(libs.room.runtime)
    annotationProcessor(libs.room.compiler)
    testImplementation(libs.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
}