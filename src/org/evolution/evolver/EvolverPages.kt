/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.evolution.evolver

import org.evolution.evolver.pages.AboutPage
import org.evolution.evolver.pages.GesturesPage
import org.evolution.evolver.pages.LockScreenPage
import org.evolution.evolver.pages.NotificationsPage
import org.evolution.evolver.pages.PowerMenuPage
import org.evolution.evolver.pages.QuickSettingsPage
import org.evolution.evolver.pages.StatusBarPage
import org.evolution.evolver.pages.ThemesPage

/** Every page listed on the home page, in display order. */
object EvolverPages {
    val all: List<EvolverPage> =
        listOf(
            ThemesPage,
            LockScreenPage,
            StatusBarPage,
            QuickSettingsPage,
            NotificationsPage,
            PowerMenuPage,
            GesturesPage,
            AboutPage,
        )

    val visible: List<EvolverPage>
        get() = all.filter { it.isEnabled(arguments = null) }
}
