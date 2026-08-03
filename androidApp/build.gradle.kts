import com.nesyou.swiftshare.gradle.conventions.utils.application

plugins {
    id("com.nesyou.android.app")
    id("com.nesyou.compose")

    alias(libs.plugins.ksp)
}

application {
    namespace = "com.nesyou.swiftshare"

    defaultConfig {
        applicationId = "com.nesyou.swiftshare"

        versionCode = 1
        versionName = "1.0"
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
            excludes += "/META-INF/INDEX.LIST"
            excludes += "/META-INF/io.netty.versions.properties"
        }
    }

    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
        }
    }
}


dependencies {
    implementation(libs.androidx.activity.compose)

    implementation(projects.ui.root)

    ksp(libs.kotlininject.compiler)
}

ksp {
    arg("me.tatarka.inject.generateCompanionExtensions", "true")
}
