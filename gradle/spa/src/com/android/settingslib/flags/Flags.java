/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.android.settingslib.flags;

/** Stands in for the aconfig flags that SPA uses, with their values on CP4A. */
public final class Flags {
    private Flags() {}

    public static boolean enableFocusRings() {
        return true;
    }

    public static boolean enableFocusRingsReadOnly() {
        return true;
    }
}
