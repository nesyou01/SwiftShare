import com.nesyou.swiftshare.gradle.conventions.addKspDependencyForAllTargets

plugins {
    id("com.nesyou.kmp")
    id("com.nesyou.kmp.library")
    id("com.nesyou.compose")

    alias(libs.plugins.ksp)
}

kotlin {
    android {
        namespace = "com.nesyou.swiftshare.ui.shared"
    }

    sourceSets {
        commonMain {
            dependencies {
                api(projects.ui.core)

                api(projects.data.core)


                api(projects.ui.home)
                api(projects.ui.filepicker)

                implementation(projects.data.db)

                implementation(libs.circuitx.gestureNavigation)
                implementation(libs.circuit.serialization)
            }
        }
    }
}


addKspDependencyForAllTargets(libs.kotlininject.compiler)

ksp {
    arg("me.tatarka.inject.generateCompanionExtensions", "true")
}
