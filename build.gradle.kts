plugins {
    kotlin("jvm") version "2.2.10"
    application
}

group = "com.pluralsight"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation("org.jetbrains.kotlinx:kotlinx-datetime:0.7.1")
}

application {
    mainClass.set("com.pluralsight.carvedRockInventory.MainKt")
}

tasks.getByName<JavaExec>("run") {
    standardInput = System.`in`
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(19)
}