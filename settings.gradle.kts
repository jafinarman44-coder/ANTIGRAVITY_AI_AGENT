// LIFEEASY — Copyright (c) 2026 MAHADI HASAN JEWEL
// Unauthorized use, reproduction, or distribution is prohibited.

pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
}

rootProject.name = "LIFEEASY"

include(":app")
include(":core:designsystem")
include(":core:domain")
include(":core:data")
include(":core:security")
include(":feature:agent")
include(":feature:memory")
include(":feature:voice")
include(":feature:recording")
include(":feature:transcription")
include(":feature:insight")
include(":feature:docs")
include(":feature:monitor")
include(":feature:chat")
include(":feature:model")
include(":feature:settings")
