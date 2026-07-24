import org.jetbrains.kotlin.gradle.plugin.KotlinPlatformType

plugins {
    id("com.nesyou.kmp")
    id("com.nesyou.kmp.library")

    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.kotlin.parcelize)
}

kotlin {
    android {
        namespace = "com.nesyou.swiftshare.ui.navigation"
    }

    targets.configureEach {
        val isAndroidTarget = platformType == KotlinPlatformType.androidJvm

        compilations.configureEach {
            compileTaskProvider.configure {
                compilerOptions {
                    if (isAndroidTarget) {
                        freeCompilerArgs.addAll(
                            "-P",
                            "plugin:org.jetbrains.kotlin.parcelize:additionalAnnotation=com.nesyou.swiftshare.ui.navigation.Parcelize",
                        )
                    }
                }
            }
        }
    }

    sourceSets {
        commonMain {
            dependencies {
                implementation(libs.circuit.runtime)
                implementation(libs.kotlinx.serialization)
            }
        }
    }
}
