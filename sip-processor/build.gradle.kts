plugins {
    alias(libs.plugins.kotlin.jvm)
    `java-library`
}

group = "com.xingzhi.circulation"
version = rootProject.version

kotlin {
    jvmToolchain(17)
}

dependencies {
    implementation(libs.ksp.api)
}

java {
    withSourcesJar()
}
