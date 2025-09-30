
// To extend gradle itself with plugins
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
//
//    // For custom repos
//    repositories.maven("https://my.location/repo"){ // For personal repository that is mirroring maven
//        credentials.username = "..."
//        credentials.password = "..."
//    }

    // For locally developed gradle plugins - include them here
    includeBuild("gradle/plugins")
//    includeBuild("gradle/platform")
}


// Where other components/repositories can be found
dependencyResolutionManagement {
    repositories.mavenCentral()
    repositories.google()
//    repositories.maven("https://my.location/repo"){ // For personal repository that is mirroring maven
//        credentials.username = "..."
//        credentials.password = "..."
//    }

    // To include other components like patched libraries from maven central
//    includeBuild(".../my-other-project")
}

// Give a fixed name to the build - optional but will be derived from folder name if not set
// Fixed name in case the folder name changes on other devices or on git
rootProject.name = "my-project"

// Components - considered separate projects. include libraries, app/modules, etc
include("app")
include("business-logic")
include("data-model")
//include(":gradle:platform")
include(":platform")
project(":platform").projectDir = file("gradle/platform")