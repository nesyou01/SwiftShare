plugins {
    id("com.nesyou.kmp")
    id("com.nesyou.kmp.library")
    id("com.nesyou.compose")
}

kotlin {
    android {
        namespace = "com.nesyou.swiftshare.ui.core"
    }

    sourceSets {
        commonMain {
            dependencies {
                api(libs.compose.ui)
                api(libs.compose.runtime)
                api(libs.compose.foundation)
                api(libs.compose.material3)
                api(libs.compose.components.resources)
                api(libs.compose.uiToolingPreview)
                api(projects.common.resources)

                api(libs.circuit.foundation)
                api(libs.circuit.overlay)

                api(projects.ui.navigation)

                api(libs.androidx.lifecycle.runtimeCompose)

                api(libs.kotlinx.collections)
                api(libs.coil.compose)

                implementation(libs.compose.components.resources)
            }
        }
    }
}
