plugins {
    id("com.nesyou.kmp")
    id("com.nesyou.kmp.library")

    alias(libs.plugins.kotlin.serialization)
}

kotlin {
    android {
        namespace = "com.nesyou.swiftshare.data.settings"
    }

    sourceSets {
        commonMain {
            dependencies {
                api(projects.data.core)

                implementation(libs.kotlinx.serialization)

                implementation(libs.datastore)
            }
        }

    }
}
