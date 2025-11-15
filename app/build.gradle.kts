plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
//    id("com.google.gms.google-services")
    id("com.google.devtools.ksp")
    id("com.google.gms.google-services")
    id("com.google.dagger.hilt.android")
//    kotlin("ksp")
}

android {
    namespace = "com.example.qrhub"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.qrhub"
        minSdk = 27
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        viewBinding = true
        //noinspection DataBindingWithoutKapt
        dataBinding = true
        compose = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform("com.google.firebase:firebase-bom:33.2.0"))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    implementation(platform("androidx.compose:compose-bom:2025.10.01"))
    implementation("androidx.compose.ui:ui-tooling")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.ui:ui-test-manifest")
    implementation("androidx.compose.material3:material3")


    //camera

    implementation(libs.androidx.camera.core)
    implementation(libs.androidx.camera.camera2)
    implementation(libs.androidx.camera.lifecycle)
    implementation(libs.androidx.camera.view)
    // ML Kit Barcode Scanning
//    implementation(libs.barcode.scanning)
    implementation("com.google.mlkit:barcode-scanning:17.2.0")
    // ZXing core (QR generation + decoding fallback)
    implementation(libs.zxing.android.embedded)
    implementation(libs.core)
    // Room (simple history)
    implementation(libs.androidx.room.runtime)
    ksp(libs.androidx.room.compiler)
    implementation(libs.androidx.room.ktx)
    // Lottie
    implementation(libs.lottie)
    implementation("com.airbnb.android:lottie-compose:6.4.0")

    // Coroutine + ViewModel
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.androidx.lifecycle.runtime.ktx.v261)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    // Permissions helper (optional)
    implementation(libs.dexter)
    // Glide for images
    implementation(libs.glide)
    ksp(libs.compiler)
    //materials
    implementation("androidx.compose.material:material-icons-extended:1.7.8")

    //firebase
    implementation(libs.firebase.bom)
    implementation(libs.firebase.analytics)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    // 🔹 Splash Screen API
    implementation("androidx.core:core-splashscreen:1.0.1")

// 🔹 Jetpack Compose Navigation
    implementation("androidx.navigation:navigation-compose:2.8.3")

// 🔹 Dagger Hilt (if you’re using @HiltAndroidApp, etc.)
    implementation("com.google.dagger:hilt-android:2.52")
    implementation("androidx.hilt:hilt-navigation-compose:1.2.0")

    ksp("com.google.dagger:hilt-android-compiler:2.52")
    implementation("androidx.fragment:fragment-ktx:1.8.4")
    implementation("androidx.compose.ui:ui-viewbinding:1.7.5")


    //animation
    implementation("androidx.compose.animation:animation:1.7.4")
    implementation("androidx.compose.animation:animation-core:1.7.4")

}