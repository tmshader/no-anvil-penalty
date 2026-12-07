plugins {
    id("net.fabricmc.fabric-loom")
    id("com.modrinth.minotaur")
}

val mcVersion = stonecutter.current.version
val targetJavaVersion = 25

version = "${project.property("mod_version")}+26.x"
group = project.property("maven_group") as String

base {
    archivesName.set(project.property("archives_base_name") as String)
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(targetJavaVersion)
}

dependencies {
    minecraft("com.mojang:minecraft:$mcVersion")
    implementation("net.fabricmc:fabric-loader:${project.property("loader_version")}")
}

tasks.processResources {
    val loaderVersion = project.property("loader_version") as String
    inputs.property("version", project.version)
    inputs.property("mc_range", ">=26.1")
    inputs.property("loader_version", loaderVersion)
    inputs.property("java_version", targetJavaVersion)
    filteringCharset = "UTF-8"

    filesMatching(listOf("fabric.mod.json", "no_anvil_penalty.mixins.json")) {
        expand(
            "version" to project.version,
            "mc_range" to ">=26.1",
            "loader_version" to loaderVersion,
            "java_version" to targetJavaVersion
        )
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release.set(targetJavaVersion)
}

tasks.jar {
    from(rootProject.file("LICENSE"))
}

modrinth {
    projectId.set("no-anvil-penalty")
    uploadFile.set(tasks.jar)
    gameVersions.addAll("26.1", "26.1.1", "26.1.2", "26.2", "26.3")
    syncBodyFrom.set(rootProject.file("README.md").readText())
    changelog.set(if (rootProject.file("changelog.md").exists()) rootProject.file("changelog.md").readText() else null)
    versionNumber.set("v${project.version}")
    versionName.set("No Anvil Penalty v${project.property("mod_version")} for Fabric 26.x")
}

tasks.modrinth {
    dependsOn(tasks.modrinthSyncBody)
}