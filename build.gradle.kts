import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.tasks.KotlinCompilationTask
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

import org.gradle.kotlin.dsl.withType

plugins {
    kotlin("jvm") version "2.3.0"
    application
    id("org.jetbrains.kotlinx.kover") version "0.9.1"
    id("org.openjfx.javafxplugin") version "0.1.0"
}

group = "iut.info1"
version = "1.0"

repositories {
    /*maven {
        url = uri("http://nexus.dep-info.iut-nantes.univ-nantes.prive/repository/public/")
        isAllowInsecureProtocol = true
    }*/
    mavenCentral()
}

dependencies {
    // Bibliothèque locale Flip7
    implementation(fileTree("libs") { include("iut.info1.flip7-*.jar") })

    // Tests
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.4")
    testImplementation("org.junit.jupiter:junit-jupiter-params:5.11.4")
}

kotlin {
    // Gère automatiquement le jvmTarget pour le compilateur
    jvmToolchain(21)
}

application {
    mainClass.set("MainKt")
}

tasks.test {
    useJUnitPlatform()
}

javafx {
    version = "21" // Aligné avec Java 21 pour éviter les surprises
    modules("javafx.controls", "javafx.fxml")
}