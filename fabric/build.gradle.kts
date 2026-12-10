import net.morthen.gradle.multiloader.api.Loader

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.FABRIC
}

dependencies {
    implementation("com.terraformersmc:modmenu:22.0.0-rc.1")
    implementation("maven.modrinth:iris:1.12.4+26.4-fabric")
    implementation("maven.modrinth:sodium:mc26.4-0.9.4-fabric")
}