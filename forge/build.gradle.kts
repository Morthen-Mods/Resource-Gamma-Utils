import net.morthen.gradle.multiloader.api.Loader

plugins {
    id("net.morthen.gradle.multiloader")
}

multiloader {
    loader = Loader.FORGE

    // Forge reads the mixin configs from the jar manifest and the run arguments
    mixins = listOf(
        "$modId.mixins.json"
    )
}

// The Iris compat doesn't exist on Forge
tasks.named<JavaCompile>("compileJava") {
    exclude("net/morthen/resource_gamma_util/mixins/compat/**")
}

tasks.processResources {
    exclude("resource_gamma_util.compat.mixins.json")
}

tasks.named<Jar>("sourcesJar") {
    exclude("net/morthen/resource_gamma_util/mixins/compat/**")
    exclude("resource_gamma_util.compat.mixins.json")
}
