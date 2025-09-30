import com.example.gradle.Slf4jSimpleRule


plugins {
    id("java") // Java core functionality
    id("com.diffplug.spotless") // add dependency to the plugins build.gradle
//    id("com.autonomousapps.dependency-analysis") // Can analyze code to tell you which dependencies should have api scope
}

// To access source sets
sourceSets.main{
    // Configure where source sets are located
//    java.setSrcDirs(listOf(layout.projectDirectory.dir("sources")))
}
sourceSets.test

// If you need to write different types of tests
// To create different source sets
sourceSets.create("integrationTest")

// Component metadata rules can be set to change what external dependencies are needed or not
dependencies.components{
    // Inside the <> is the rule implementation to apply to the dependency
    withModule<Slf4jSimpleRule>("org.slf4j:slf4j-simple")
}

java { // Extension of the Kotlin DSL that the java plugin adds
    toolchain.languageVersion.set((JavaLanguageVersion.of(17))) // Defines version of java to use for testing and compiling java code
}

// To configure all tasks of a certain type, use type notation
tasks.withType<JavaCompile>().configureEach{
    options.encoding = "UTF-8"
}

// If accessor is not available use .named for instance tasks.named<JavaCompile>("compileJava")
// esp in groovy?

// To configure the compile java task
tasks.compileJava{

    // Set the java encoding to be sure
    options.encoding = "UTF-8"

}

tasks.compileTestJava{
    options.encoding = "UTF-8"
}

tasks.test{

}

tasks.javadoc{

}