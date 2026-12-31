/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.evolution.evolver.pages

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.PowerSettingsNew
import org.evolution.evolver.EvolverPage
import org.evolution.evolver.IconColor
import org.evolution.evolver.R

object PowerMenuPage :
    EvolverPage(
        name = "PowerMenu",
        titleRes = R.string.power_menu_title,
        summaryRes = R.string.power_menu_summary,
        icon = Icons.Outlined.PowerSettingsNew,
        iconColor = IconColor.Orange,
    )
