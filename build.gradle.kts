plugins {
    id("java-library")
    id("com.gradleup.shadow") version "9.3.1"
    id("run-hytale")
}

group = providers.gradleProperty("pluginGroup").get()
version = providers.gradleProperty("pluginVersion").get()
description = providers.gradleProperty("pluginDescription").get()

repositories {
    mavenLocal()
    mavenCentral()
}

dependencies {
    // Hytale Server API (provided by server at runtime)
    compileOnly(files("libs/HytaleServer.jar"))

    // Common dependencies (will be bundled in JAR)
    implementation("com.google.code.gson:gson:2.10.1")
    implementation("org.jetbrains:annotations:24.1.0")

    // Test dependencies
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.0")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

// Configure server testing
runHytale {
    // TODO: Update this URL when Hytale server is available
    jarUrl = "https://fill-data.papermc.io/v1/objects/d5f47f6393aa647759f101f02231fa8200e5bccd36081a3ee8b6a5fd96739057/paper-1.21.10-115.jar"
}

tasks {
    // Disable standard JAR generation
    jar {
        enabled = false
    }

    // Configure Java compilation
    compileJava {
        options.encoding = Charsets.UTF_8.name()
        options.release = 25
    }

    // Configure resource processing
    processResources {
        filteringCharset = Charsets.UTF_8.name()
        duplicatesStrategy = DuplicatesStrategy.INCLUDE
        
        val props = mapOf(
            "pluginName" to providers.gradleProperty("pluginName").get(),
            "pluginGroup" to providers.gradleProperty("pluginGroup").get(),
            "pluginVersion" to providers.gradleProperty("pluginVersion").get(),
            "pluginAuthor" to providers.gradleProperty("pluginAuthor").get(),
            "pluginDescription" to providers.gradleProperty("pluginDescription").get(),
            "mainClass" to providers.gradleProperty("mainClass").get()
        )
        
        filesMatching("manifest.json") {
            expand(props)
        }
    }

    // Configure ShadowJar (bundle dependencies)
    shadowJar {
        // Use the pluginName from gradle.properties
        archiveBaseName.set(providers.gradleProperty("pluginName"))
        archiveClassifier.set("")

        // Relocate dependencies to avoid conflicts
        relocate("com.google.gson", "${providers.gradleProperty("pluginGroup").get()}.libs.gson")

        // Minimize JAR size (removes unused classes)
        minimize()
    }

    // Configure tests
    test {
        useJUnitPlatform()
    }

    // Make build depend on shadowJar
    build {
        dependsOn(shadowJar)
    }
}

// Configure Java toolchain
java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}

sourceSets {
    main {
        resources {
            srcDir("src/main/resources")
            include("Server/**")
            srcDir(".")
            include("manifest.json")
            include("config.json")
        }
    }
}
