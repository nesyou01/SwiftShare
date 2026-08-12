import com.nesyou.swiftshare.gradle.conventions.addKspDependencyForAllTargets

plugins {
    id("com.nesyou.kmp")
    id("com.nesyou.kmp.library")

    alias(libs.plugins.ksp)
    alias(libs.plugins.androidx.room)
}

kotlin {
    android {
        namespace = "com.nesyou.swiftshare.data.shared"
    }

    sourceSets {
        androidMain {
            dependencies {
                implementation(libs.coil.video)

                implementation(libs.ktor.client.okhttp)
            }
        }
        
        commonMain {
            dependencies {
                api(projects.common.domain)
                api(projects.data.core)

                implementation(projects.data.media)
                implementation(projects.data.connection)
                implementation(projects.data.settings)

                implementation(libs.coil.network)

                api(libs.ktor.client.core)
                api(libs.kotlinx.serialization)

                implementation(libs.bundles.ktor)

                implementation(libs.androidx.room.runtime)
                implementation(libs.androidx.room.paging)
                implementation(libs.androidx.sqlite.bundled)
            }
        }

        iosMain {
            dependencies {
                implementation(libs.ktor.client.darwin)
            }
        }
    }
}


room {
    schemaDirectory("$projectDir/schemas")
}

addKspDependencyForAllTargets(libs.androidx.room.compiler)
