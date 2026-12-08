// SPDX-License-Identifier: GPL-3.0-or-later
// Pure-Kotlin implementation of the QBook format: parsing, validation, rich text, QMath,
// answer checking and quiz assembly. No Android dependencies, so it is unit-tested on the JVM
// and can be reused by desktop tools.
plugins {
    alias(libs.plugins.kotlin.jvm)
}

java { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
kotlin { compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17) } }

dependencies {
    implementation(libs.kotlinx.serialization.json)
    testImplementation(libs.kotlin.test)
    testImplementation(libs.junit)
}
