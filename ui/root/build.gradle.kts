import com.nesyou.swiftshare.gradle.conventions.addKspDependencyForAllTargets

plugins {
    id("com.nesyou.kmp")
    id("com.nesyou.kmp.library")
    id("com.nesyou.compose")

    alias(libs.plugins.ksp)
}

kotlin {
    android {
        namespace = "com.nesyou.swiftshare.ui.root"
    }

    sourceSets {
        commonMain {
            dependencies {
                api(projects.ui.shared)

                api(projects.shared)

                api(projects.ui.home)
                api(projects.ui.send)
                api(projects.ui.receive)
                api(projects.ui.settings)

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
