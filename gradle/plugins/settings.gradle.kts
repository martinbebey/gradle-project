
// should also define Repository where gradle can locate other libraries or plugin we might depend on
dependencyResolutionManagement{
    repositories.gradlePluginPortal()
}

// To avoid including java plugins in each module
include("java-plugins")