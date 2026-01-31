rootProject.name = "WatchShop"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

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


include(":app")
include(":core:data")
include(":core:di")
include(":core:domian")
include(":core:presentation")

include(":feature:watches:impl:data")
include(":feature:watches:impl:domain")
include(":feature:watches:impl:presentation")

include(":feature:watchDetails:impl:data")
include(":feature:watchDetails:impl:domain")
include(":feature:watchDetails:impl:presentation")

include(":feature:basket:impl:data")
include(":feature:basket:impl:domain")
include(":feature:basket:impl:presentation")
include(":feature:watchDetails:di")

include(":feature:basket:di")
include(":feature:watches:di")
include(":feature:basket:impl")
include(":feature:basket:api")
include(":feature:basket:api:nav")
include(":feature:watches:api:nav")
include(":feature:watches:impl")
include(":feature:watchDetails:api:nav")
include(":feature:watchDetails:impl")
