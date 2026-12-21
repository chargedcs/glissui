plugins {
    id("com.android.library") version "9.5.0"
    id("org.jetbrains.kotlin.plugin.compose") version "2.4.21"
    id("maven-publish")
}

group = "dev.gliss"
version = "0.1.0"

android {
    namespace = "dev.gliss.ui"
    compileSdk {
        version = release(37) { minorApiLevel = 1 }
    }

    defaultConfig {
        minSdk = 33
    }

    buildFeatures {
        compose = true
    }

    publishing {
        singleVariant("release")
    }
}

dependencies {
    api("androidx.compose.foundation:foundation:1.13.0")
    api("androidx.compose.material3:material3:1.5.0")
    api("dev.chrisbanes.haze:haze-glass:2.1.0")
}

afterEvaluate {
    publishing {
        publications {
            create<MavenPublication>("release") {
                from(components["release"])
                groupId = "dev.gliss"
                artifactId = "glissui"
                version = "0.1.0"
            }
        }
    }
}
