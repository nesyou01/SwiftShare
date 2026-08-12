
plugins {
    id("com.nesyou.kmp")
    id("com.nesyou.kmp.library")
    id("com.nesyou.compose")
}

kotlin {
    android {
        namespace = "com.nesyou.swiftshare.ui.settings"
    }

    sourceSets {
        commonMain {
            dependencies {
                implementation(projects.ui.shared)

                api(projects.data.settings)
                implementation(projects.data.connection)
            }
        }
    }
}

