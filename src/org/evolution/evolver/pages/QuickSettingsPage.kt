/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.evolution.evolver.pages

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Dashboard
import org.evolution.evolver.EvolverPage
import org.evolution.evolver.IconColor
import org.evolution.evolver.R

object QuickSettingsPage :
    EvolverPage(
        name = "QuickSettings",
        titleRes = R.string.quick_settings_title,
        summaryRes = R.string.quick_settings_summary,
        icon = Icons.Outlined.Dashboard,
        iconColor = IconColor.Pink,
    )
