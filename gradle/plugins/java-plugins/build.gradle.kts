
// To tell gradle this is a project in which we write gradle plugins using kotlin dsl
plugins{
    `kotlin-dsl` //id("kotlin-dsl")

    // To write convention plugins in groovy DSL (domain-specific language)
    // Then remove all the .kts extensions of files so they become groovy scripts?
    // In groovy
    id("groovy-gradle-plugin")
}

dependencies{
    implementation("com.diffplug.spotless:spotless-plugin-gradle:6.8.0")
}