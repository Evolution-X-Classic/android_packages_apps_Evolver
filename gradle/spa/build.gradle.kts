/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

import com.android.build.api.dsl.LibraryExtension

plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.compose.compiler)
}

val systemLibs = rootDir.resolve("system_libs")
val spa = systemLibs.resolve("SettingsLib/Spa")

check(spa.exists()) { "Run ./pull-system-libs.sh first" }

configure<LibraryExtension> {
    namespace = "com.android.settingslib.spa"
    compileSdk { version = release(37) { minorApiLevel = 1 } }

    defaultConfig { minSdk = 37 }

    sourceSets {
        named("main") {
            java.directories.add("src")
            kotlin.directories.addAll(listOf("$spa/spa/src", "$spa/search/src"))
            res.directories.add("$spa/spa/res")
        }
    }
}

dependencies {
    api(project(":color"))
    api(fileTree(systemLibs) { include("*.jar") })
    api(libs.androidx.appcompat)
    api(libs.androidx.compose.foundation)
    api(libs.androidx.compose.material.icons)
    api(libs.androidx.compose.material.ripple)
    api(libs.androidx.compose.material3)
    api(libs.androidx.compose.ui.tooling.preview)
    api(libs.androidx.graphics.shapes)
    api(libs.androidx.lifecycle.runtime.compose)
    api(libs.androidx.navigation.compose)
    api(libs.androidx.window)
    api(libs.lottie.compose)
    api(libs.material)
    api(libs.mpandroidchart)
}
