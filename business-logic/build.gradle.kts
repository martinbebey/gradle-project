// Gives meaning to components/modules/subprojects
// In this case the meaning is a java library
plugins{
    id("my-java-library")
}

//java{ // Extension of the Kotlin DSL that the java plugin adds
//    toolchain.languageVersion.set((JavaLanguageVersion.of(17))) // Defines version of java to use for testing and compiling java code
//}

dependencies{
    // First you need scope/configuration
    implementation(project(":data-model")) // depends on the data-model module
    implementation("org.apache.commons:commons-lang3:3.12.0")
}