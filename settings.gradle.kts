rootProject.name = "SwiftShare"

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    includeBuild("gradle/build-logic")

    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
    }
}

include(":androidApp")
include(":ui:root")
include(":ui:core")
include(":data:core")
include(":ui:navigation")
include(":ui:home")
include(":common:resources")
include(":ui:send")
include(":data:media")
include(":common:domain")
include(":shared")
include(":ui:receive")
include(":data:connection")
include(":lib:scanner")
include(":ui:settings")
include(":data:settings")
include(":ui:shared")
