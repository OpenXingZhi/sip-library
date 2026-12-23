plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.ksp)
}

group = "com.xingzhi.circulation"
version = "2.11.16"

kotlin {
    jvmToolchain(17)
}

dependencies {
    implementation(project(":"))
    ksp(project(":sip-processor"))
    testImplementation(libs.junit)
}

tasks.test {
    useJUnit()
}
