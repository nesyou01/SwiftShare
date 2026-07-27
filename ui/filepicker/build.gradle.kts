
plugins {
    id("com.nesyou.kmp")
    id("com.nesyou.kmp.library")
    id("com.nesyou.compose")
}

kotlin {
    android {
        namespace = "com.nesyou.swiftshare.ui.filepicker"
    }

    sourceSets {
        commonMain {
            dependencies {
                api(projects.ui.core)

                implementation(projects.data.core)

                implementation(libs.haze.blur)
            }
        }
    }
}

