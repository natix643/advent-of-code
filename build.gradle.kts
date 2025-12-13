plugins {
    kotlin("jvm") version "1.9.25"
    groovy
    id("org.springframework.boot") version "3.4.0"
    id("io.spring.dependency-management") version "1.1.7"
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}

springBoot {
    mainClass.set("aoc.year2024.day18.Day18bKt")
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.apache.groovy:groovy")
    implementation("org.apache.groovy:groovy-json")
}
