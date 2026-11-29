plugins {
    kotlin("jvm") version "2.4.21"
    groovy
    id("org.springframework.boot") version "4.2.0"
    id("io.spring.dependency-management") version "1.1.7"
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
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
