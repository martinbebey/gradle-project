

plugins {
    id("java") // Java core functionality
    id("com.diffplug.spotless") // add dependency to the plugins build.gradle
}

java { // Extension of the Kotlin DSL that the java plugin adds
    toolchain.languageVersion.set((JavaLanguageVersion.of(17))) // Defines version of java to use for testing and compiling java code
}