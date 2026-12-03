plugins {
    kotlin("jvm") version "2.4.21"
}

repositories {
    mavenCentral()
    mavenLocal {
        content { includeGroup("io.github.erichoswald") }
    }
}

val junitVersion = "6.1.0"
val assertKVersion = "0.28.1"
val varifyVersion = "0.1.0"

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter:$junitVersion")
    testImplementation("com.willowtreeapps.assertk:assertk-jvm:$assertKVersion")
    testImplementation("io.github.erichoswald:varify:$varifyVersion")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:$junitVersion")
}

tasks.test {
    useJUnitPlatform()
    systemProperty("varify.reportToStandardOutput", "true")
    testLogging.showStandardStreams = true
}
