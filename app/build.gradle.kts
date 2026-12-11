plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android {
    namespace = "com.emergingsciences.axiom"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.emergingsciences.axiom"
        minSdk = 26; targetSdk = 35
        versionCode = 1; versionName = "1.0.0"
    }
    signingConfigs {
        create("release") {
            val p = System.getenv("KS_PATH")
            if (p != null) {
                storeFile = file(p); storePassword = System.getenv("KS_PASS")
                keyAlias = System.getenv("KS_ALIAS"); keyPassword = System.getenv("KS_PASS")
            }
        }
    }
    buildTypes { release { isMinifyEnabled = false; signingConfig = signingConfigs.getByName("release") } }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
}
dependencies { implementation("androidx.webkit:webkit:1.12.1") }
