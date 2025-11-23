plugins {
    // Standard Android Application Plugin
    alias(libs.plugins.android.application)
    // Standard Kotlin Android Plugin
    alias(libs.plugins.kotlin.android)
    // CRITICAL: Compose Compiler plugin for Kotlin 2.0+
    alias(libs.plugins.androidx.compose.compiler)
    // Optional: Kotlin Symbol Processing (KSP) if you are using libraries like Room or Hilt
    // alias(libs.plugins.google.ksp)
}

android {
    namespace = "com.example.caremate"

    // Set to the current latest Stable API (34/35) or keep 36 if you truly need pre-release features.
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.caremate"
        minSdk = 24 // Targetting Android 7.0 for broad compatibility
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildFeatures {
        // Essential for older XML layouts
        viewBinding = true
        // Essential for Jetpack Compose
        compose = true
    }

    composeOptions {
        // This relies on the 'androidxComposeCompiler' version defined in libs.versions.toml
        kotlinCompilerExtensionVersion = libs.versions.androidxComposeCompiler.get()
    }

    buildTypes {
        release {
            isMinifyEnabled = true // Enable minification in release builds
            isShrinkResources = true // Best practice: enable resource shrinking
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    // ⭐ CRITICAL FIX: ENABLE JAVA 8+ API DESUGARING
    compileOptions {
        // Must be set to true to enable the desugaring process
        isCoreLibraryDesugaringEnabled = true
        // Set to 1.8 for compatibility with the desugaring library
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    kotlinOptions {
        // Set to 1.8 to match the Java compatibility level
        jvmTarget = "1.8"
    }

    // Best Practice: To avoid conflicts with AndroidX and other namespaces
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {




    // ⭐ CRITICAL FIX: ADD DESUGARING LIBRARY (Required for java.time support on minSdk < 26)
    coreLibraryDesugaring(libs.desugar.jdk.libs) // Assuming you alias this in libs.versions.toml

    // --- Core Android & Utility ---
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.splashscreen)

    // --- Jetpack Compose Dependencies ---
    implementation(libs.androidx.activity.compose)
    // Import Compose BOM to manage versions consistently
    implementation(platform(libs.androidx.compose.bom))

    // CRITICAL: Core UI components needed for KeyboardOptions, etc.
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics) // Separate graphics dependency (best practice)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)

    // FIX: ADDED EXTENDED ICONS LIBRARY to resolve icons like ListAlt, Assignment, etc.
    implementation(libs.androidx.material.icons.extended) // Assuming alias is created

    // XML Material dependency (if still using XML views)
    implementation(libs.material)

    // ViewModel Integration
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)

    // --- Navigation Components ---
    // Note: You have both fragment/ui KTX (XML) and compose navigation. Keep both if migrating.
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)
    implementation(libs.androidx.navigation.compose)

    // --- Coroutines ---
    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.androidx.lifecycle.runtime.compose.android)

    // --- Third-Party/Other Modules ---
    implementation(libs.ads.mobile)

    // --- Debug/Testing ---
    debugImplementation(libs.androidx.ui.tooling) // Compose Tooling
    debugImplementation(libs.androidx.ui.test.manifest) // Compose Testing Manifest

    // Standard JUNIT
    testImplementation(libs.junit)

    // Testing Aliases
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    // Compose Testing BOM
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)

    // Trace Processor (Moved to androidTestImplementation as it's a testing tool)
    androidTestImplementation(libs.androidx.benchmark.traceprocessor.android)
}