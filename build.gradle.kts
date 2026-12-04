import gg.meza.stonecraft.mod

plugins {
    id("gg.meza.stonecraft")
    id("java-library")
    id("org.jetbrains.kotlin.jvm") version "2.4.21"
    id("maven-publish")
    id("idea")
}

kotlin {
    jvmToolchain(
        if (stonecutter.current.version.startsWith("1.21.")) 21 else 25
    )
}

modSettings {
    clientOptions {
        guiScale = 3
        narrator = false
        darkBackground = true
    }

    variableReplacements =
        mapOf(
            "minecraftVersionVirtual" to stonecutter.current.version,
            "forgeLoaderVersion" to
                    if (project.mod.isForge) {
                        project.mod
                            .prop("forge_version")
                            .substringAfter("-")
                            .substringBefore(".")
                    } else {
                        ""
                    },
        )
}

repositories {
    if (mod.isNeoforge) maven {
            name = "Kotlin for Forge"
            url = uri("https://thedarkcolour.github.io/KotlinForForge/")
        }
    else maven { // for Mod Menu
            name = "Terraformers"
            url = uri("https://maven.terraformersmc.com/")
        }

    maven {
        name = "ziro's maven"
        url = uri("https://maven.ziroau.com")
    }
}


dependencies {
    // Kotlin for Forge
    if (mod.isNeoforge) {
        implementation(
            "thedarkcolour:kotlinforforge-neoforge:${project.mod.prop("kotlin_forge_version")}"
        )
    }

    val isModernFabric =
        mod.isFabric && mod.minecraftVersion.startsWith("26.")

    // Permission Validator API
    val permissionValidatorVersion =
        "${project.mod.prop("permissionvalidator_version")}:${project.mod.loader}-mc${project.mod.minecraftVersion}"

    val permissionValidator =
        include("com.ziroau:permissionvalidator:$permissionValidatorVersion")!!

    add(
        if (isModernFabric || mod.isNeoforge) "api" else "modApi",
        permissionValidator
    )

    // SQL drivers
    api(include("org.xerial:sqlite-jdbc:${project.mod.prop("sqlite_jdbc_version")}")!!)
    api(include("com.mysql:mysql-connector-j:${project.mod.prop("mysql_jdbc_version")}")!!)
    api(include("com.zaxxer:HikariCP:${project.mod.prop("hikaricp_version")}")!!)

    // Fabric Mod Menu
    if (mod.isFabric) {
        val modMenu =
            "com.terraformersmc:modmenu:${project.mod.prop("modmenu_version")}"

        add(
            if (isModernFabric) "localRuntime" else "modLocalRuntime",
            modMenu
        )
    }
}

publishMods {
    modrinth {
        if (mod.isFabric) requires("fabric-api")
        if (mod.isNeoforge) requires("kotlin-for-forge")
        embeds("permission-validator")

        environment.set(SERVER_ONLY_CLIENT_OPTIONAL)
    }
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])
            // One Maven module per loader, one version per Minecraft version:
            //   studio.artificery:artificerylib-fabric:1.0.0+mc1.21.1
            // so every Stonecutter variant gets its own POM / module metadata.
            artifactId = "${property("mod.id")}-${mod.loader}"
        }
    }
    repositories {
        // Only registered when ARTIFICERY_MAVEN_DIR is set (by .github/actions/publish-gh-maven).
        // Task: publishAllPublicationsToArtificeryMavenRepository
        providers.environmentVariable("ARTIFICERY_MAVEN_DIR").orNull?.let { dir ->
            maven {
                name = "artificeryMaven"
                url = uri(dir)
            }
        }
    }
}
