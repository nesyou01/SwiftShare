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
            }
        }
        
        commonMain {
            dependencies {
                api(projects.common.domain)
                api(projects.data.core)

                implementation(projects.data.media)
                implementation(projects.data.connection)

                implementation(libs.coil.network)

                implementation(libs.androidx.room.runtime)
                implementation(libs.androidx.room.paging)
                implementation(libs.androidx.sqlite.bundled)
            }
        }
    }
}


room {
    schemaDirectory("$projectDir/schemas")
}

addKspDependencyForAllTargets(libs.androidx.room.compiler)
