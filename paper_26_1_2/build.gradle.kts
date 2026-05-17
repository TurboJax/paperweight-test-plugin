plugins {
  id("io.papermc.paperweight.userdev")
}

dependencies {
  paperweight.paperDevBundle("26.1.2.build.+")

  compileOnly(project(":paper"))
}

tasks.withType<JavaCompile>().configureEach {
  options.release = 25
}