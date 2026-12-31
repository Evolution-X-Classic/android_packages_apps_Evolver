/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.evolution.evolver.pages

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.SignalCellularAlt
import org.evolution.evolver.EvolverPage
import org.evolution.evolver.IconColor
import org.evolution.evolver.R

object StatusBarPage :
    EvolverPage(
        name = "StatusBar",
        titleRes = R.string.status_bar_title,
        summaryRes = R.string.status_bar_summary,
        icon = Icons.Outlined.SignalCellularAlt,
        iconColor = IconColor.Pink,
    )
