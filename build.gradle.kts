plugins {
    alias(libs.plugins.shadow)
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.ksp)
    `java-library`
    `maven-publish`
}

dependencies {
    api(project(":sip-annotations"))
    ksp(project(":sip-processor"))
    implementation(libs.com.ceridwen.util)
    implementation(libs.org.apache.commons.lang3)
    implementation(libs.commons.net)
    implementation(libs.commons.logging)
    runtimeOnly(libs.io.netty.transport)
    implementation(libs.io.netty.handler)
    runtimeOnly(libs.org.bouncycastle.bcpkix.jdk18on)
    testImplementation(libs.junit)
}

group = "com.xingzhi.circulation"
version = "2.11.16"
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

tasks.named("check") {
    dependsOn(":sip-custom-fixture:test")
}

configurations {
    shadowRuntimeElements {
        outgoing {
            capability("com.xingzhi.circulation:sip-droid:$version")
        }
    }
}

tasks.shadowJar {
    archiveClassifier = "droid"
    relocate("org.apache", "shaded.org.apache")
    configurations = listOf(project.configurations.compileClasspath.get())
    dependencies {
        exclude(dependency(libs.junit.get()))
        exclude(dependency("org.hamcrest:hamcrest-core"))
        exclude(dependency("io.netty:.*:.*"))
        exclude(dependency("org.jetbrains.kotlin:.*:.*"))
        exclude(dependency("org.jetbrains:.*:.*"))
    }
    mergeServiceFiles()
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
