plugins {
    alias(libs.plugins.android.application)
    // Aplica el plugin de Firebase: lee app/google-services.json en cada compilación
    alias(libs.plugins.google.services)
}

android {
    namespace = "com.example.examenandroid"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.example.examenandroid"
        minSdk = 26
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
    buildFeatures {
        // Activa View Binding: genera una clase de binding por layout (p. ej. ActivityMainBinding)
        viewBinding = true
    }
}

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)

    // Firebase
    // El BoM (platform) unifica las versiones de todas las libs de Firebase.
    implementation(platform(libs.firebase.bom))
    // Authentication: login/registro con correo y contraseña. Hereda la versión del BoM.
    implementation(libs.firebase.auth)
    // Cloud Firestore: base de datos del Ejercicio 1 (lista de empleados).
    implementation(libs.firebase.firestore)

    // Retrofit: consumo de la API REST de pizzas (Ejercicio 2).
    implementation(libs.retrofit)
    implementation(libs.retrofit.converter.gson)
    implementation(libs.okhttp.logging)
    // Coil: carga las imágenes de las pizzas desde su URL.
    implementation(libs.coil)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
}