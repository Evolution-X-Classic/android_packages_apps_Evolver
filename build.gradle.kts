/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

import com.android.build.api.dsl.ApplicationExtension

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.compose.compiler)
}

configure<ApplicationExtension> {
    namespace = "org.evolution.evolver"
    compileSdk { version = release(37) { minorApiLevel = 1 } }

    defaultConfig {
        applicationId = "org.evolution.evolver"
        minSdk = 37
        targetSdk = 37
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    // Installs next to the Evolver of the ROM.
    buildTypes { getByName("debug") { applicationIdSuffix = ".dev" } }

    sourceSets {
        named("main") {
            manifest.srcFile("AndroidManifest.xml")
            kotlin.directories.add("src")
            res.directories.add("res")
        }
        named("debug") { manifest.srcFile("debug/AndroidManifest.xml") }
        named("androidTest") { kotlin.directories.add("tests/src") }
    }
}

dependencies {
    implementation(project(":spa"))

    debugImplementation(libs.androidx.compose.ui.test.manifest)

    androidTestImplementation(libs.androidx.compose.ui.test)
    androidTestImplementation(libs.androidx.test.ext)
    androidTestImplementation(libs.androidx.test.runner)
    androidTestImplementation(libs.truth)
}
