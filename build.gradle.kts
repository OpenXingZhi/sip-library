plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.ksp)
    `java-library`
    `maven-publish`
}

dependencies {
    ksp(project(":sip-processor"))
    compileOnly(libs.commons.net)
    compileOnly(libs.io.netty.handler)
    testImplementation(libs.junit)
    testImplementation(libs.commons.net)
    testImplementation(libs.io.netty.handler)
    testRuntimeOnly(libs.io.netty.transport)
    testRuntimeOnly(libs.org.bouncycastle.bcpkix.jdk18on)
}

group = "com.xingzhi.circulation"
version = "2.11.18"
description = "Ceridwen's SIP Circulation Library for Java"

kotlin {
    jvmToolchain(17)
}

java {
    withJavadocJar()
    withSourcesJar()
}

tasks.test {
    useJUnit()
}

publishing {
    repositories {
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/OpenXingZhi/sip-library")
            credentials(PasswordCredentials::class)
        }
        maven {
            name = "localFixture"
            url = uri(layout.buildDirectory.dir("local-repo"))
        }
    }
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
    }
}
