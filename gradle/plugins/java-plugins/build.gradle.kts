
// To tell gradle this is a project in which we write gradle plugins using kotlin dsl
plugins{
    `kotlin-dsl` //id("kotlin-dsl")
}

dependencies{
    implementation("com.diffplug.spotless:spotless-plugin-gradle:6.8.0")
}