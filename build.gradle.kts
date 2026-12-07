plugins {
    id("net.fabricmc.fabric-loom-remap")
    id("com.modrinth.minotaur")
}

val mcVersion = stonecutter.current.version
val isPre117 = stonecutter.compare(mcVersion, "1.17") < 0
val isPost1205 = stonecutter.compare(mcVersion, "1.20.5") >= 0
val targetJavaVersion = if (isPre117) 8 else 21

val rangeLabel = if (isPost1205) "1.20.5-1.21.11" else "1.16-1.20.4"
val mcRange = if (isPost1205) ">=1.20.5 <26.1" else ">=1.16 <1.20.5"

version = "${project.property("mod_version")}+$rangeLabel"
group = project.property("maven_group") as String

base {
    archivesName.set(project.property("archives_base_name") as String)
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(targetJavaVersion)
}

dependencies {
    minecraft("com.mojang:minecraft:$mcVersion")
    mappings(loom.officialMojangMappings())
    modImplementation("net.fabricmc:fabric-loader:${project.property("loader_version")}")
}

tasks.processResources {
    val loaderVersion = project.property("loader_version") as String
    inputs.property("version", project.version)
    inputs.property("mc_range", mcRange)
    inputs.property("loader_version", loaderVersion)
    inputs.property("java_version", targetJavaVersion)
    filteringCharset = "UTF-8"

    filesMatching(listOf("fabric.mod.json", "no_anvil_penalty.mixins.json")) {
        expand(
            "version" to project.version,
            "mc_range" to mcRange,
            "loader_version" to loaderVersion,
            "java_version" to targetJavaVersion
        )
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    if (targetJavaVersion >= 9) {
        options.release.set(targetJavaVersion)
    }
}

tasks.jar {
    from(rootProject.file("LICENSE"))
}

modrinth {
    projectId.set("no-anvil-penalty")
    uploadFile.set(tasks.remapJar)
    loaders.add("fabric")
    if (isPost1205) {
        gameVersions.addAll(
            "1.20.5", "1.20.6",
            "1.21", "1.21.1", "1.21.2", "1.21.3", "1.21.4", "1.21.5", "1.21.6", "1.21.7", "1.21.8", "1.21.9", "1.21.10", "1.21.11"
        )
    } else {
        gameVersions.addAll(
            "1.16", "1.16.1", "1.16.2", "1.16.3", "1.16.4", "1.16.5",
            "1.17", "1.17.1",
            "1.18", "1.18.1", "1.18.2",
            "1.19", "1.19.1", "1.19.2", "1.19.3", "1.19.4",
            "1.20", "1.20.1", "1.20.2", "1.20.3", "1.20.4"
        )
    }
    changelog.set(if (rootProject.file("changelog.md").exists()) rootProject.file("changelog.md").readText() else null)
    versionNumber.set("v${project.version}")
    versionName.set("No Anvil Penalty v${project.property("mod_version")} for Fabric $rangeLabel")
}