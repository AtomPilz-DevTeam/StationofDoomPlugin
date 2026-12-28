import net.minecrell.pluginyml.bukkit.BukkitPluginDescription
import net.minecrell.pluginyml.paper.PaperPluginDescription

plugins {
    id("java")
    id("xyz.jpenilla.run-paper") version "3.2.0"
    id("de.eldoria.plugin-yml.paper") version "0.9.0"
    id("io.papermc.paperweight.userdev") version "2.0.0-beta.24"
    id("maven-publish")
    id("com.modrinth.minotaur") version "2.+"
}

val minecraftVersion = "26.3"
val pluginVersion: String = "1.16.0" + if (System.getenv("runnumber") != null) "." + System.getenv("runnumber") else ""

group = "com.github.atompilz-devteam"
version = pluginVersion

repositories {
    mavenLocal()
    maven { url = uri("https://repo.papermc.io/repository/maven-public/") }
}

dependencies {
    paperLibrary("com.google.code.gson:gson:2.15.0")
    paperLibrary("club.minnced:discord-webhooks:0.8.4")
    paperweight.paperDevBundle("$minecraftVersion.build.278-stable")
    paperLibrary("org.postgresql:postgresql:42.7.15")
    paperLibrary("de.chojo.sadu:sadu-postgresql:2.4.2")
    paperLibrary("de.chojo.sadu:sadu-datasource:2.4.2")
    paperLibrary("de.chojo.sadu:sadu-queries:2.4.2")
    paperLibrary("com.zaxxer:HikariCP:7.1.0")
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}

tasks {
    runServer {
        minecraftVersion(minecraftVersion)
    }

    withType<JavaCompile> {
        options.encoding = "UTF-8"
    }

    compileJava {
        options.encoding = "UTF-8"
    }
}

modrinth {
    token.set(System.getenv("MODRINTH_TOKEN"))
    projectId.set("NgIVqJpi")
    versionNumber.set(pluginVersion)
    val releaseType = if (System.getenv("modrinthrelease") == "release") "release" else "alpha"
    versionType.set(releaseType)
    uploadFile.set(tasks.jar)
    gameVersions.add(minecraftVersion)
    loaders.addAll("paper", "purpur", "folia")
    syncBodyFrom = rootProject.file("README.md").readText()
}

publishing {
    publications {
        create<MavenPublication>("release") {
            groupId = "com.github.atompilz-devteam"
            artifactId = "stationofdoom"
            version = pluginVersion
            from(components["java"])
        }

        create<MavenPublication>("snapshot") {
            groupId = "com.github.atompilz-devteam"
            artifactId = "stationofdoom"
            version = "$pluginVersion-SNAPSHOT"
            from(components["java"])
        }
    }
}


paper {
    name = "StationOfDoom"
    version = pluginVersion
    description = ""

    main = "de.j.stationofdoom.main.Main"
    loader = "de.j.stationofdoom.main.RuntimeLibraries"

    generateLibrariesJson = true

    foliaSupported = true

    apiVersion = "1.20"

    load = BukkitPluginDescription.PluginLoadOrder.STARTUP
    authors = listOf("LuckyProgrammer")

}