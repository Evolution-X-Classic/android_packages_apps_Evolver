/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.evolution.evolver.pages

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Palette
import org.evolution.evolver.EvolverPage
import org.evolution.evolver.IconColor
import org.evolution.evolver.R

object ThemesPage :
    EvolverPage(
        name = "Themes",
        titleRes = R.string.themes_title,
        summaryRes = R.string.themes_summary,
        icon = Icons.Outlined.Palette,
        iconColor = IconColor.BlueVariant,
    )
