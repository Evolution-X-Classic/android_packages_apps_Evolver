/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        // From pull-system-libs.sh
        exclusiveContent {
            forRepository { maven(rootDir.resolve("system_libs/m2repository")) }
            filter { includeModule("androidx.compose.material3", "material3-android") }
        }
        google()
        mavenCentral()
        maven("https://jitpack.io") { content { includeGroup("com.github.PhilJay") } }
    }
}

rootProject.name = "Evolver"

include(":color", ":spa")

project(":color").projectDir = file("gradle/color")

project(":spa").projectDir = file("gradle/spa")
