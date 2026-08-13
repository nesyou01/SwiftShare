
plugins {
    id("com.nesyou.kmp")
    id("com.nesyou.kmp.library")
    id("com.nesyou.compose")
}

kotlin {
    android {
        namespace = "com.nesyou.swiftshare.ui.send"
    }

    sourceSets {
        commonMain {
            dependencies {
                api(projects.ui.shared)

                api(projects.data.media)
                implementation(projects.data.connection)
                implementation(projects.lib.scanner)

                implementation(libs.moko.permissions.compose)
                implementation(libs.moko.permissions.camera)

                implementation(libs.haze.blur)

                implementation(libs.paging.compose)
            }
        }
    }
}

