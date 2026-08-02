plugins {
    id("com.nesyou.kmp")
    id("com.nesyou.kmp.library")

    alias(libs.plugins.kotlin.serialization)
}

kotlin {
    android {
        namespace = "com.nesyou.swiftshare.data.connection"
    }

    sourceSets {
        commonMain {
            dependencies {
                api(projects.common.domain)

                api(projects.data.core)

                implementation(libs.bundles.ktor.server)
                implementation(libs.kotlinx.serialization)
            }
        }
    }
}
