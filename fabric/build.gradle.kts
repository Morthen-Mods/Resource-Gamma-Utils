import net.morthen.gradle.multiloader.api.Loader

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.FABRIC
}

dependencies {
    implementation("com.terraformersmc:modmenu:21.0.0")
    compileOnly("maven.modrinth:iris:1.11.6+26.3-fabric")
}