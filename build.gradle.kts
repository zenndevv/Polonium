plugins {
    id("io.papermc.paperweight.core") version "2.0.0-beta.19" apply false
}

val mcVersion = providers.gradleProperty("mcVersion").get()
val poloniumVersion = providers.gradleProperty("poloniumVersion").get()

val paperMavenPublicUrl = "https://repo.papermc.io/repository/maven-public/"

subprojects {
    tasks.withType<JavaCompile>().configureEach {
        options.encoding = Charsets.UTF_8.name()
        options.release = 21
        options.isFork = true
        options.compilerArgs.addAll(listOf("-Xlint:-deprecation", "-Xlint:-removal"))
    }

    tasks.withType<Javadoc>().configureEach {
        options.encoding = Charsets.UTF_8.name()
    }

    tasks.withType<ProcessResources>().configureEach {
        filteringCharset = Charsets.UTF_8.name()
    }

    repositories {
        mavenCentral()
        maven(paperMavenPublicUrl)
    }
}

tasks.register("printMinecraftVersion") {
    println(mcVersion)
}

tasks.register("printPoloniumVersion") {
    println(poloniumVersion)
}