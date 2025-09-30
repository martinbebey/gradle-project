// Gives meaning to components/modules/subprojects
// In this case the meaning is a java library
plugins{
    id("my-java-library")
}

//java{ // Extension of the Kotlin DSL that the java plugin adds
//    toolchain.languageVersion.set((JavaLanguageVersion.of(17))) // Defines version of java to use for testing and compiling java code
//}

dependencies{
    // Add dependency to the platform that contains dependency constraints with versions
    implementation(platform("com.example:platform"))

    // First you need scope/configuration
    // implementation = scope/configuration followed by coordinates and version to point to component
    implementation(project(":data-model")) // depends on the data-model module
    implementation(libs.commons.lang)
    implementation(libs.slf4j.api)

    testImplementation("org.junit.jupiter:junit-jupiter-api")

    // Also need an engine to execute the test
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine")

    // For Integration testing source sets
//    integrationTestImplementation("")

    // api scope only on java libraries and not on applications
    // dependencies added here are transitively available during compilation to other components
    // DO NOT USE this if you don't know what you're doing, and only use implementation to keep
    // track of who depends on what and can access what
//    api("")

//    runtimeOnly("group:name") // <-- only at runtime
//    compileOnly("group:name") // <-- only at compile time
}

//configurations{
//    compileClasspath // <- Compile time "view" (aka variant)
//    runtimeClasspath // <- Runtime "view" (aka variant)
//    compileClasspath.extendsFrom(implementation, compileOnly)
//    runtimeClasspath.extendsFrom(implementation, runtimeOnly)
//}