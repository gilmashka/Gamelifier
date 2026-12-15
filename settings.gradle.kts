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
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Gamelifier"
include(":app")
include(":core:network")
include(":core:database")
include(":core:ui")
include(":feature:catalog:api")
include(":feature:catalog:impl")
include(":feature:game:api")
include(":feature:game:impl")
include(":core:firebase")
include(":feature:auth:impl")
include(":feature:auth:api")
