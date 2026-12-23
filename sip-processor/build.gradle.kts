plugins {
    alias(libs.plugins.kotlin.jvm)
    `java-library`
    `maven-publish`
}

group = "com.xingzhi.circulation"
version = "2.11.16"

kotlin {
    jvmToolchain(17)
}

dependencies {
    implementation(project(":sip-annotations"))
    implementation(libs.ksp.api)
}

java {
    withSourcesJar()
}

publishing {
    repositories {
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/OpenXingZhi/sip-library")
            credentials(PasswordCredentials::class)
        }
    }
    publications {
        create<MavenPublication>("maven") {
            artifactId = "sip-processor"
            from(components["java"])
        }
    }
}
