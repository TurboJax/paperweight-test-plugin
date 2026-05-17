plugins {
  `my-conventions`
  id("io.papermc.paperweight.userdev")
}

dependencies {
  implementation(project(":paper_hooks"))

  paperweight.paperDevBundle("26.1.2.build.+")
}

tasks.withType<JavaCompile>().configureEach {
  options.release = 25
}