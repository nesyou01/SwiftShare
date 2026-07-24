plugins {
    `kotlin-dsl`
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(17)
    }
}

dependencies {
    compileOnly(libs.android.multiplatform.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.compose.gradlePlugin)
    compileOnly(libs.composeCompiler.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("kotlinMultiplatform") {
            id = "com.nesyou.kmp"
            implementationClass = "com.nesyou.swiftshare.gradle.conventions.KotlinMultiplatformConventionPlugin"
        }

        register("kotlinMultiplatformLibrary") {
            id = "com.nesyou.kmp.library"
            implementationClass = "com.nesyou.swiftshare.gradle.conventions.KotlinMultiplatformLibraryPlugin"
        }

        register("AndroidApp") {
            id = "com.nesyou.android.app"
            implementationClass = "com.nesyou.swiftshare.gradle.conventions.AndroidApplicationConventionPlugin"
        }

        register("Compose") {
            id = "com.nesyou.compose"
            implementationClass = "com.nesyou.swiftshare.gradle.conventions.ComposeConventionPlugin"
        }
    }
}