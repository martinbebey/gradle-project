plugins{
    id("java-platform") // Similar to BOM == Bill Of Material
}

// Add a group to the platform so that you can addres it as something to depend on
group = "com.example"
version = "1.0.0"

javaPlatform.allowDependencies()
dependencies{
    api(platform("org.junit:junit-bom:5.8.2"))
    api(platform("com.fasterxml.jackson:jackson-bom:2.13.3")) // This will pull all the dependency constraints from this platform
}

// One way to centralize dependency versions is by using dependency constraints
// In a platform project only scope you need is api (available to others transitively)
dependencies.constraints{
    api("org.apache.commons:commons-lang3:3.12.0")
    api("org.slf4j:slf4j-api:1.7.36")
    api("org.slf4j:slf4j-simple:1.7.36")

//    api("com.google.guava:guava:28.0-jre") // Gradle might select higher due to transitive dependencies
//    {
//        // To prevent you can add this configuration block that can even force gradle to downgrade
//        version{
//            strictly("...")
//            reject("...")
//        }
//    }

    // To see what other dependencies gradle might pull in use ./gradlew :app:dependencies --configuration runtimeClasspath

}