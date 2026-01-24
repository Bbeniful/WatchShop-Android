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
include(":core:domian")
include(":core:presentation")
include(":feature:watches:data")
include(":feature:watches:domian")
include(":feature:watches:presentation")
include(":feature:watchDetails:data")
include(":feature:watchDetails:domain")
include(":feature:watchDetails:presentation")
include(":feature:basket:data")
include(":feature:basket:domain")
include(":feature:basket:presentation")
include(":core:di")
include(":feature:basket:di")
include(":feature:watchDetails:di")
include(":feature:watches:di")
