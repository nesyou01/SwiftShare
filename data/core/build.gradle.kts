plugins {
    id("com.nesyou.kmp")
    id("com.nesyou.kmp.library")
}

kotlin {
    android {
        namespace = "com.nesyou.swiftshare.data.core"
    }

    sourceSets {
        commonMain {
            dependencies {
                api(libs.kotlininject.runtime)
                api(projects.common.domain)

                implementation(libs.androidx.core.ktx)
                implementation(libs.kermit)
            }
        }
    }
}


