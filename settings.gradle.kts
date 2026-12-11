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
    }
}

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

rootProject.name = "ComposeShinobiCima"

include(":app")

include(":core:model")
include(":core:domain")
include(":core:data")
include(":core:designsystem")
include(":core:ui")
include(":core:testing")

include(":feature:about")
include(":feature:detail")
include(":feature:discover")
include(":feature:favourite")
include(":feature:find")
include(":feature:home")
include(":feature:login")
include(":feature:profile")
include(":feature:splash")
include(":feature:watchlist")
