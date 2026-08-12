
plugins {
    id("com.nesyou.kmp")
    id("com.nesyou.kmp.library")
    id("com.nesyou.compose")
}

kotlin {
    android {
        namespace = "com.nesyou.swiftshare.ui.home"
    }

    sourceSets {
        commonMain {
            dependencies {
                implementation(projects.ui.shared)

                implementation(projects.data.settings)


                implementation(libs.haze.blur)
            }
        }
    }
}

