/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

import com.android.build.api.dsl.LibraryExtension

plugins { alias(libs.plugins.android.library) }

val settingsLib = rootDir.resolve("system_libs/SettingsLib")

configure<LibraryExtension> {
    namespace = "com.android.settingslib.color"
    compileSdk { version = release(37) { minorApiLevel = 1 } }

    defaultConfig { minSdk = 37 }

    sourceSets { named("main") { res.directories.add("$settingsLib/Color/res") } }
}
