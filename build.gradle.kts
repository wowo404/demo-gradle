plugins {
    java
    `maven-publish`
    id("io.freefair.lombok") version "8.11"
}

group = "org.example"
version = "1.0-SNAPSHOT"

java {
    toolchain { languageVersion.set(JavaLanguageVersion.of(17)) }
    sourceCompatibility = JavaVersion.VERSION_17
}

repositories {
    mavenCentral()
    maven {
        url = uri("http://192.168.0.201:8681/repository/maven-public/")
        isAllowInsecureProtocol = true
    }
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

tasks.test {
    useJUnitPlatform()
}

tasks.register("hello") {
    println("This is a gradle task HelloWorld demo,author:$project.author, version: $version")
}

tasks.named("hello") {
    doLast {
        println("hello task - doLast")
    }
}

tasks.register("world") {
    dependsOn("hello")
    doFirst {
        println("world task - doFirst")
    }
}

publishing {
    repositories {
        maven {
            val snapshotUrl = "http://192.168.0.201:8681/repository/maven-snapshots/"
            val releaseUrl = "http://192.168.0.201:8681/repository/maven-releases/"
            url = uri(if (version.toString().endsWith("SNAPSHOT")) snapshotUrl else releaseUrl)
            isAllowInsecureProtocol = true
            credentials {
                username = "admin"
                password = "jxmx@2021"
            }
        }
    }
}