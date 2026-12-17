import net.morthen.gradle.multiloader.api.Loader

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.NEOFORGE
}

dependencies {
    compileOnly("maven.modrinth:iris:1.10.9+26.1-fabric")
}
