pluginManagement {
    repositories {
        maven("https://maven.fabricmc.net/") {
            name = "Fabric"
        }
        maven("https://maven.kikugie.dev/snapshots")
        gradlePluginPortal()
    }
}

plugins {
    id("dev.kikugie.stonecutter") version "0.10.1"
    id("net.fabricmc.fabric-loom-remap") version "1.19-SNAPSHOT" apply false
    id("net.fabricmc.fabric-loom") version "1.19-SNAPSHOT" apply false
    id("com.modrinth.minotaur") version "2.10.0" apply false
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

stonecutter {
    create(rootProject) {
        vcsVersion = "26.3"
        versions("1.16.5", "1.20.5", "26.3")
        version("26.3", "26.3").buildscript("build.unobfuscated.gradle.kts")
    }
}