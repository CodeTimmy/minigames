plugins {
    kotlin("jvm") version "2.2.20" // Use a recent Kotlin version
}

repositories {
    maven(url = "https://repo.papermc.io/repository/maven-public/") {
        name = "papermc"
    }
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:1.21.4-R0.1-SNAPSHOT")
    compileOnly(kotlin("stdlib")) // Now resolves because the Kotlin plugin is applied
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(21))
}