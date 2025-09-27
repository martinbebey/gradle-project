import com.example.gradle.JarCount

plugins {
    id("application")
    id("my-java-base")
}

// DEFINE IN MY-JAVA-BASE SO NO NEED TO ADD THIS HERE
//java { // Extension of the Kotlin DSL that the java plugin adds
//    toolchain.languageVersion.set((JavaLanguageVersion.of(17))) // Defines version of java to use for testing and compiling java code
//}

// If we want to count the jars that make up our applications
// To run use ./gradlew :app:count --console=plain
tasks.register<JarCount>("countJars"){
    group = "My Group" // Used to group tasks
    description = "Counts!"

    allJars.from(tasks.jar)
    allJars.from(configurations.runtimeClasspath)

    // Output
    countFile.set(layout.buildDirectory.file("gen/count.txt"))
}

// If you want a custom zip task
// To run use ./gradlew :app:tasks or ./gradlew :app:bundle --console=plain
tasks.register<Zip>("bundle"){
    group = "My Group" // Used to group tasks
    description = "Package it all!"

    // Specify files to include in the zip
    from(tasks.jar) // Package the output of the jar file
    from(configurations.runtimeClasspath)

    // Configure the output where the zip file should go
    destinationDirectory.set(layout.buildDirectory.dir("distribution"))
}

// To say our custom tasks are part of the build lifecycle
tasks.build{
    dependsOn(tasks.named("bundle"))
}

// Wiring tasks together using dependency
tasks.register("buildAll"){
    dependsOn(tasks.build)
    dependsOn(tasks.named("countJars"))
}