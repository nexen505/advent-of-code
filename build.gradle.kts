plugins {
    kotlin("jvm") version "2.5.0"
}

dependencies {
    implementation(platform("tools.jackson:jackson-bom:3.3.1"))
    implementation("tools.jackson.module:jackson-module-kotlin")

    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")
}

tasks {
    wrapper {
        gradleVersion = "9.9.4"
    }
}
