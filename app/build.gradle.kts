/*
 * Kintsugi Java Transaction Creation Demo
 * This project demonstrates creating tax transactions using the Kintsugi Tax Platform Java SDK
 */

plugins {
    // Apply the Kotlin JVM plugin using the version catalog
    alias(libs.plugins.kotlin.jvm)
    
    // Apply the application plugin to add support for building a CLI application
    application
}

repositories {
    mavenCentral()
}

dependencies {
    // Basic Kotlin dependencies
    implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk8")
    
    // Kintsugi Tax Platform Java SDK
    implementation("com.trykintsugi:kintsugi-tax-java-sdk:0.10.0")
    
    // Testing dependencies
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testImplementation(libs.junit.jupiter.engine)
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

// Apply a specific Java toolchain to ease working on different environments.
java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(17)
    }
}

application {
    // Define the main class for the application.
    mainClass = "com.kintsugi.demo.AppKt"
}

tasks.named<Test>("test") {
    useJUnitPlatform()
}
