plugins {
    id("application")
    id("my-java-base")
}

// DEFINE IN MY-JAVA-BASE SO NO NEED TO ADD THIS HERE
//java { // Extension of the Kotlin DSL that the java plugin adds
//    toolchain.languageVersion.set((JavaLanguageVersion.of(17))) // Defines version of java to use for testing and compiling java code
//}