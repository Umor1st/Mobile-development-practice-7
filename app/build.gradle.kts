import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

val localProperties = Properties().apply {
    val file = rootProject.file("local.properties")
    if (file.exists()) load(file.reader(Charsets.UTF_8))
}

fun getSecret(key: String): String? {
    val envVal = System.getenv(key)?.trim()
    if (!envVal.isNullOrEmpty()) return envVal

    return localProperties.entries
        .firstOrNull { it.key.toString().trim().removePrefix("\uFEFF") == key }
        ?.value?.toString()?.trim()
}

android {
    namespace = "com.umor1st.practice7"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.umor1st.practice7"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = "1.0.1"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        create("release") {
            val keystorePath = getSecret("KEYSTORE_PATH")
            if (!keystorePath.isNullOrEmpty()) {
                storeFile = rootProject.file(keystorePath)
                storePassword = getSecret("KEY_STORE_PASSWORD")
                keyAlias = getSecret("KEY_ALIAS")
                keyPassword = getSecret("KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            isDebuggable = false
            signingConfig = signingConfigs.getByName("release")
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
    // Kaspresso
    androidTestImplementation(libs.kaspresso)
    androidTestImplementation(libs.kaspresso.compose)

    configurations.all {
        resolutionStrategy.force("androidx.concurrent:concurrent-futures:1.1.0")
    }

}