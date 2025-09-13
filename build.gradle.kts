plugins {
    kotlin("jvm") version "1.9.0"
    application
}

group = "ca.hendriks"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

sourceSets {
    create("intTest") {
        compileClasspath += sourceSets.main.get().output
        runtimeClasspath += sourceSets.main.get().output
    }
}

val intTestImplementation by configurations.getting {
    extendsFrom(configurations.implementation.get())
}
val intTestRuntimeOnly by configurations.getting

configurations["intTestRuntimeOnly"].extendsFrom(configurations.runtimeOnly.get())


dependencies {
    testImplementation(kotlin("test"))
    testImplementation("io.kotest:kotest-runner-junit5-jvm:5.7.2")
    testImplementation("io.kotest:kotest-assertions-core-jvm:5.7.2")
    testImplementation("io.kotest:kotest-framework-datatest-jvm:5.7.2")
    testImplementation(kotlin("test"))
    intTestImplementation("io.cucumber:cucumber-java8:7.15.0")
    intTestRuntimeOnly("org.junit.platform:junit-platform-launcher")
    intTestImplementation("io.cucumber:cucumber-junit-platform-engine:7.15.0")
    intTestImplementation("org.junit.platform:junit-platform-suite")
    intTestImplementation("org.junit.jupiter:junit-jupiter-api:5.10.0")
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(8)
}

application {
    mainClass.set("MainKt")
}
