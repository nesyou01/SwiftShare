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

    signingConfigs {
        named("debug") {
            keyAlias = properties["keyAlias"].toString()
            keyPassword = properties["keyPassword"].toString()
            storeFile = file(properties["storeFilePath"].toString())
            storePassword = properties["storePassword"].toString()
        }
    }

    buildTypes {
        release {
            isDebuggable = false
            isShrinkResources = true
            isMinifyEnabled = true
            signingConfig = signingConfigs.getByName("debug")
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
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
