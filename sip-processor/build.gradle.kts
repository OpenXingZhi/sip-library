plugins {
    alias(libs.plugins.kotlin.jvm)
    `java-library`
}

group = "com.xingzhi.circulation"
version = "2.11.18"

kotlin {
    jvmToolchain(17)
}

dependencies {
    implementation(libs.ksp.api)
}

java {
    withSourcesJar()
}
