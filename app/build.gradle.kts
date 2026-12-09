plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.github.jmlb23.gitexample"
    compileSdk {
        version = release(libs.versions.android.compileSdk.get().toInt()) {
            minorApiLevel = libs.versions.android.compileSdkMinor.get().toInt()
        }
    }

    defaultConfig {
        applicationId = "com.github.jmlb23.gitexample"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    buildFeatures {
        compose = true
    }
}


dependencies {
    implementation(project(":di"))
    implementation("androidx.navigation:navigation-compose:2.4.2")
    implementation("androidx.compose.ui:ui:1.2.0-beta02")
    implementation("org.jetbrains.kotlin:kotlin-stdlib:1.7.20")
    implementation("com.google.android.material:material:1.6.0")
    implementation("androidx.compose.material3:material3:1.0.0-alpha12")
    implementation("androidx.core:core-splashscreen:1.0.0-rc01")
    implementation("androidx.compose.material:material:1.2.0-beta02")
    implementation("androidx.compose.ui:ui-tooling-preview:1.2.0-beta02")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.4.1")
    implementation("androidx.activity:activity-compose:1.4.0")
    testImplementation("junit:junit:4.13.2")
    implementation("io.insert-koin:koin-android:3.2.0")
    implementation("io.insert-koin:koin-androidx-compose:3.2.0")
    implementation("com.google.accompanist:accompanist-systemuicontroller:0.17.0")
    implementation("com.google.accompanist:accompanist-placeholder-material:0.24.6-alpha")
    implementation("com.google.accompanist:accompanist-placeholder:0.24.6-alpha")
    implementation("io.coil-kt:coil-compose:2.0.0-rc02")
    implementation("com.google.accompanist:accompanist-navigation-animation:0.24.5-alpha")
    androidTestImplementation("androidx.test.ext:junit:1.1.3")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.4.0")
    androidTestImplementation("androidx.compose.ui:ui-test-junit4:1.1.1")
    debugImplementation("androidx.compose.ui:ui-tooling:1.1.1")
}
