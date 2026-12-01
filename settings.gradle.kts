pluginManagement {
    repositories {
        mavenLocal()
        gradlePluginPortal()
        maven(url = "https://maven.minecraftforge.net/")
        maven(url = "https://maven.parchmentmc.org/")
        maven(url = "https://kneelawk.com/maven")
        maven(url = "https://maven.architectury.dev/")
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.7.0"
}
rootProject.name = "cyberwareplus"

// Configure the output before ForgeGradle captures paths for its tasks and launch arguments.
val checkout = rootDir.canonicalFile.toPath()
val inOneDrive = listOf("OneDrive", "OneDriveConsumer", "OneDriveCommercial")
    .mapNotNull { System.getenv(it)?.takeIf(String::isNotBlank) }
    .any { checkout.startsWith(file(it).canonicalFile.toPath()) }
if (inOneDrive) {
    val checkoutId = java.util.UUID.nameUUIDFromBytes(checkout.toString().toByteArray())
    val output = gradle.gradleUserHomeDir.resolve("local-builds/cyberwareplus/$checkoutId")
    gradle.beforeProject {
        if (path == ":") layout.buildDirectory.set(output)
    }
}
