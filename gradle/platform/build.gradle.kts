plugins{
    id("java-platform") // Similar to BOM == Bill Of Material
}

// Add a group to the platform so that you can addres it as something to depend on
group = "com.example"

javaPlatform.allowDependencies()
dependencies{
    api(platform("com.fasterxml.jackson:jackson-bom:2.13.3")) // This will pull all the dependency constraints from this platform
}

// One way to centralize dependency versions is by using dependency constraints
// In a platform project only scope you need is api (available to others transitively)
dependencies.constraints{
    api("org.apache.commons:commons-lang3:3.12. 0")
    api("org.slf4j:slf4j-api:1.7.36")
    api("org.slf4j:slf4j-simple:1.7.36")
}