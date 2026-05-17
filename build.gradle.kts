import xyz.jpenilla.runpaper.task.RunServer

plugins {
  `java-library`
  id("io.papermc.paperweight.userdev") version "2.0.0-beta.21" apply false
  id("xyz.jpenilla.run-paper") version "3.0.2"
  id("com.gradleup.shadow") version "9.4.1"
}

group = "org.turbojax"
version = "1.0.0"

dependencies {
  // Loading projects
  implementation(project(":paper"))
  implementation(project(":paper_1_17_1", configuration = "reobf"))
  implementation(project(":paper_1_19_4", configuration = "reobf"))
  implementation(project(":paper_26_1_2"))
}

java.disableAutoTargetJvm()

// Putting the jars together
tasks.assemble {
  dependsOn(tasks.shadowJar)
}

tasks.shadowJar {
  mergeServiceFiles()

  // Needed for mergeServiceFiles to work properly in Shadow 9+
  filesMatching("META-INF/services/**") {
    duplicatesStrategy = DuplicatesStrategy.INCLUDE
  }
}

// Registering custom tasks
tasks.runServer {
  minecraftVersion("26.1.2")
}

tasks.register("run1_17_1", RunServer::class) {
  minecraftVersion("1.17.1")
  pluginJars.from(tasks.shadowJar.flatMap { it.archiveFile })
  runDirectory = layout.projectDirectory.dir("run1_17_1")
  systemProperties["Paper.IgnoreJavaVersion"] = true
}

tasks.register("run1_19_4", RunServer::class) {
  minecraftVersion("1.19.4")
  pluginJars.from(tasks.shadowJar.flatMap { it.archiveFile })
  runDirectory = layout.projectDirectory.dir("run1_19_4")
  systemProperties["Paper.IgnoreJavaVersion"] = true
}

subprojects {
  apply(plugin="java-library")

  tasks.jar {
    manifest.attributes("paperweight-mappings-namespace" to "mojang")
  }

  java {
    toolchain.languageVersion = JavaLanguageVersion.of(25)
  }

  repositories {
    maven("https://repo.papermc.io/repository/maven-public/")
  }

  tasks.withType<JavaCompile>().configureEach {
    options.release = 17
  }

  tasks.withType<Javadoc>().configureEach {
    options.encoding = "UTF-8"
  }
}