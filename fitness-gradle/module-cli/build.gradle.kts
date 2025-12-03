plugins {
    application
}
dependencies {
    implementation(project(":module-core"))
    implementation("org.fusesource.jansi:jansi:2.4.2")
}
application {
    mainClass.set("by.gstu.project.cli.Main")
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

tasks.named<JavaExec>("run") {
    standardInput = System.`in`
    systemProperty("file.encoding", "Cp866")
}