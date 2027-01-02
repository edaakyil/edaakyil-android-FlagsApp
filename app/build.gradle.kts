import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.ksp)
    alias(libs.plugins.google.hilt)
}

val localProperties = Properties().apply {
    val file = rootProject.file("local.properties")

    if (file.exists()) {
        file.inputStream().use { load(it) } // file.inputStream()..use(::load)
    }
}

val apiUsername: String = localProperties.getProperty("API_USERNAME") ?: ""

android {
    namespace = "com.edaakyil.app.flags"
    //compileSdk = 37
    compileSdk {
        version = release(37) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.edaakyil.app.flags"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = "1.0.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        buildConfigField(type = "String", name = "API_USERNAME", value = "\"$apiUsername\"")
        buildConfigField("String", "RESTCOUNTRIES_API_KEY", "\"${localProperties.getProperty("RESTCOUNTRIES_API_KEY", "")}\"")
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.foundation)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.runtime)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.ui.graphics)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)

    implementation(libs.androidx.compose.material.icons.extended)
    ksp(libs.kotlin.metadata.jvm)

    // For Navigation
    implementation(libs.androidx.navigation.compose)

    // For ViewModel
    implementation(libs.androidx.lifecycle.viewmodel.compose)

    // For Hilt
    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)
    //implementation("androidx.hilt:androidx-hilt-navigation-compose:1.2.0") // implementation(libs.androidx.hilt.navigation.compose)
    implementation(libs.androidx.hilt.navigation.compose)

    // For SplashScreen
    implementation(libs.androidx.core.splashscreen)

    // For Retrofit
    implementation(libs.retrofit)
    // Retrofit with Gson Converter
    //implementation("com.squareup.retrofit2:converter-gson:3.0.0")
    // Retrofit with Kotlin serialization Converter
    implementation(libs.retrofit2.kotlinx.serialization.converter)
    // Kotlin serialization
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.okhttp)
    // For Gson
    //implementation("com.google.code.gson:gson:2.15.0")

    // For Coil
    //implementation("io.coil-kt:coil-compose:2.4.0")
    implementation(libs.coil.compose)
    implementation(libs.coil.svg)  // It will be opened if necessary
    //implementation(libs.coil.network.okhttp)   // It will be opened if necessary

    // The local test dependencies
    testImplementation(libs.junit)
    testImplementation(libs.kotlinx.coroutines.test)

    // For Room
    implementation(libs.androidx.room3.runtime)
    ksp(libs.androidx.room3.compiler)

    // For Preferences DataStore
    implementation(libs.androidx.datastore.preferences)
}