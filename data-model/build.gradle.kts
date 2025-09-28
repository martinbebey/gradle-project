
// Gives meaning to components/modules/subprojects
// In this case the meaning is a java library
plugins{
    id("my-java-base")
//    id("my-java-library") // Automatically applies id("java")
}

//java{ // Extension of the Kotlin DSL that the java plugin adds
//    toolchain.languageVersion.set((JavaLanguageVersion.of(17))) // Defines version of java to use for testing and compiling java code
//}

dependencies{
    // Add dependency to the platform that contains dependency constraints with versions
    implementation(platform("com.example:platform"))
}