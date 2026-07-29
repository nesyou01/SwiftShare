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
                api(projects.common.domain)

                api(projects.data.core)

                implementation(libs.androidx.room.runtime)

                implementation(libs.paging.common)

                implementation(libs.filekit)
            }
        }
    }
}
