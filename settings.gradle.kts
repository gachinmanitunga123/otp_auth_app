pluginManagement {

    plugins{
        id("org.jetbrains.kotlin.android") version "2.0.10" apply false
        id("org.jetbrains.kotlin.plugin.compose") version "2.0.10" apply false
    }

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
    }
}

rootProject.name = "PswdAuthoApp"
include(":app")
 