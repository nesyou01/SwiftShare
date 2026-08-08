
plugins {
    id("com.nesyou.kmp")
    id("com.nesyou.kmp.library")
    id("com.nesyou.compose")
}

kotlin {
    android {
        namespace = "com.nesyou.swiftshare.ui.receive"
    }

    sourceSets {
        commonMain {
            dependencies {
                api(projects.ui.core)

                implementation(libs.qrose)

                api(projects.data.connection)
            }
        }
    }
}

