plugins {
    id("com.nesyou.kmp")
    id("com.nesyou.kmp.library")
}

kotlin {
    android {
        namespace = "com.nesyou.swiftshare.data.media"
    }

    sourceSets {
        commonMain {
            dependencies {
                api(projects.data.core)
            }
        }
    }
}
