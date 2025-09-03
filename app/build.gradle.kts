// Gives meaning to components/modules/subprojects
// In this case the meaning is a java pplication
plugins{
    id("my-application")
}

//java{ // Extension of the Kotlin DSL that the java plugin adds
//    toolchain.languageVersion.set((JavaLanguageVersion.of(17))) // Defines version of java to use for testing and compiling java code
//}