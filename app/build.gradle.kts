import java.util.Properties

plugins {
    alias(libs.plugins.android.gradle.plugin)
    alias(libs.plugins.org.jetbrains.kotlin.android)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kotlin.serialization)

    id("com.google.devtools.ksp")
    id("com.google.dagger.hilt.android")
}

android {
    namespace = "com.plum.superheroapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.plum.superheroapp"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }

        //get api key from local.properties
        val properties = Properties()
        properties.load(project.rootProject.file("local.properties").inputStream())
        buildConfigField("String", "PRIVATE_API_KEY", properties.getProperty("PRIVATE_API_KEY"))
        buildConfigField("String", "PUBLIC_API_KEY", properties.getProperty("PUBLIC_API_KEY"))
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    implementation(libs.material)
    implementation(libs.core.ktx)
    implementation(libs.lifecycle.runtime.ktx)
    implementation(libs.activity.compose)
    implementation(platform(libs.compose.bom))
    implementation(libs.ui)
    implementation(libs.ui.graphics)
    implementation(libs.ui.tooling.preview)
    implementation(libs.androidx.material)
    implementation(libs.androidx.material3.android)

    //api
    implementation(libs.retrofit)
    implementation(libs.converter.gson)

    //di
    implementation(libs.androidx.hilt.navigation.compose)
    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)

    //show images and download
    implementation(libs.coil.compose)
    implementation(libs.coil.network.okhttp)

    //database
    implementation(libs.androidx.room.runtime)
    ksp(libs.androidx.room.compiler)

    //navigation
    implementation(libs.navigation.compose)

    //json serialization
    implementation(libs.kotlinx.serialization.json)

    //http interceptor
    implementation(libs.logging.interceptor)


    debugImplementation(libs.androidx.ui.tooling)
}
