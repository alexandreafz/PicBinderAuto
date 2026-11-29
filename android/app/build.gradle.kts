plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.alexandre.picbinderauto"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.alexandre.picbinderauto"
        minSdk = 26
        targetSdk = 36
        versionCode = 6
        versionName = "1.1.1"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            // Uso pessoal, instalado pelo cabo: assinado com a chave de debug.
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17
    }
}
