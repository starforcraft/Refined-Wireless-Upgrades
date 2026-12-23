plugins {
    id("com.refinedmods.refinedarchitect.common")
}

repositories {
    maven {
        name = "Refined Storage"
        url = uri("https://maven.creeperhost.net")
        content {
            includeGroup("com.refinedmods.refinedstorage")
        }
    }
    maven {
        name = "JEI"
        url = uri("https://maven.blamejared.com/")
    }
}

val modVersion = providers.gradleProperty("modVersion").get()

refinedarchitect {
    version = modVersion
    common()
    publishing {
        maven = true
    }
}

neoForge {
    accessTransformers.from(rootProject.file("neoforge/src/main/resources/META-INF/accesstransformer.cfg"))
}

base {
    archivesName.set("refinedwirelessupgrades-common")
}

val minecraftVersion = providers.gradleProperty("minecraftVersion").get()
val refinedstorageVersion = providers.gradleProperty("refinedstorageVersion").get()
val refinedstorageQuartzArsenalVersion = providers.gradleProperty("refinedstorageQuartzArsenalVersion").get()
val jeiVersion = providers.gradleProperty("jeiVersion").get()

dependencies {
    api(libs.apiguardian)
    compileOnly("io.github.llamalad7:mixinextras-common:0.5.5")
    api("com.refinedmods.refinedstorage:refinedstorage-common:${refinedstorageVersion}")
    api("com.refinedmods.refinedstorage:refinedstorage-quartz-arsenal-common:${refinedstorageQuartzArsenalVersion}")

    api("mezz.jei:jei-${minecraftVersion}-common-api:${jeiVersion}")
    api("mezz.jei:jei-${minecraftVersion}-common:${jeiVersion}")
}
