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
        androidMain {
            dependencies {
                implementation(libs.ktor.server.netty)
                implementation(libs.ktor.server.tls)

                implementation(libs.bundles.ktor.server)
            }
        }

        commonMain {
            dependencies {
                api(projects.common.domain)

                api(projects.data.core)

                implementation(libs.ktor.client.core)

                implementation(libs.kotlinx.serialization)
            }
        }

        iosMain {
            dependencies{
                implementation(libs.ktor.server.cio)
            }
        }
    }
}
