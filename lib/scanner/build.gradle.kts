plugins {
    id("com.nesyou.kmp")
    id("com.nesyou.kmp.library")
    id("com.nesyou.compose")
}

kotlin {
    android {
        namespace = "com.nesyou.swiftshare.lib.scanner"
    }

    sourceSets {
        androidMain {
            dependencies {
                implementation(libs.mlkit.barcode.scanning)
                implementation(libs.camera.camera2)
                implementation(libs.camera.compose)
                implementation(libs.camera.lifecycle)
            }
        }
        commonMain {
            dependencies {
                implementation(libs.compose.ui)
            }
        }
    }
}

