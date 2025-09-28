// Gives meaning to components/modules/subprojects
// In this case the meaning is a java pplication
plugins{
    id("my-application")
}

//java{ // Extension of the Kotlin DSL that the java plugin adds
//    toolchain.languageVersion.set((JavaLanguageVersion.of(17))) // Defines version of java to use for testing and compiling java code
//}

// Tell gradle which main class is the entry point
application{
    mainClass.set("com.example.MyApplication")
}

dependencies{
    // Add dependency to the platform that contains dependency constraints with versions
    implementation(platform("com.example:platform"))

    // First you need scope/configuration
    implementation(project(":data-model")) // depends on the data-model module
    implementation(project(":business-logic"))

    // For slf4j logger implementations
    runtimeOnly("org.slf4j:slf4j-simple")
}