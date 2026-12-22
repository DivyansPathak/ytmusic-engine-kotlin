plugins {
    kotlin("jvm") version "2.3.21"
    `maven-publish`
}

group = "com.github.DivyansPathak"
version = "1.2.0"

repositories {
    mavenCentral()
}

dependencies {
    implementation("io.ktor:ktor-client-core:3.6.3")
    implementation("io.ktor:ktor-client-cio:3.6.3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.11.0")

    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}

// 1. Force Java compiler to output Java 17 bytecode
java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

// 2. Force Kotlin compiler to output Java 17 bytecode
tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile> {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])

            groupId = "com.github.DivyansPathak"
            artifactId = "ytmusic-engine-kotlin"
            version = project.version.toString()
        }
    }
}