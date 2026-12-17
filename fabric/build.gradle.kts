import net.morthen.gradle.multiloader.api.Loader

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.FABRIC
}

val modMenu = providers.gradleProperty("mod_menu").get()

dependencies {
    implementation("com.terraformersmc:modmenu:$modMenu")
    compileOnly("maven.modrinth:iris:1.10.9+26.1-fabric")
}
