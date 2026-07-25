plugins {
    id("com.nesyou.kmp")
    id("com.nesyou.kmp.library")
    id("com.nesyou.compose")
}

kotlin {
    android {
        namespace = "com.nesyou.swiftshare.common.resources"

        androidResources {
            enable = true
        }
    }

    sourceSets {
        commonMain {
            dependencies {
                api(libs.compose.components.resources)
                implementation(libs.compose.runtime)
            }
        }
    }
}


compose.resources {
    publicResClass = true
    packageOfResClass = "com.nesyou.swiftshare.common.resources"
}
