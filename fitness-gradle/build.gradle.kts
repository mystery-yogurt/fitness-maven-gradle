allprojects {
    repositories {
        mavenCentral()
    }
}

tasks.register("helloWorld") {
    doLast {
        println("task from Gradle")
    }
}