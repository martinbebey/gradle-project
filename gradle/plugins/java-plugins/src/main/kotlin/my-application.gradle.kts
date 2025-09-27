plugins {
    id("application")
    id("my-java-base")
}

// DEFINE IN MY-JAVA-BASE SO NO NEED TO ADD THIS HERE
//java { // Extension of the Kotlin DSL that the java plugin adds
//    toolchain.languageVersion.set((JavaLanguageVersion.of(17))) // Defines version of java to use for testing and compiling java code
//}

// If you want a custom zip task
// To run use ./gradlew :app:tasks or ./gradlew :app:bundle --console=plain
tasks.register<Zip>("bundle"){
    group = "My group" // Used to group tasks
    description = "Package it all!"

    // Specify files to include in the zip
    from(tasks.jar) // Package the output of the jar file
    from(configurations.runtimeClasspath)

    // Configure the output where the zip file should go
    destinationDirectory.set(layout.buildDirectory.dir("distribution"))
}