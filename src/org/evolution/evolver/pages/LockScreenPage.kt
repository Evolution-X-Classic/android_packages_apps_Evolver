/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.evolution.evolver.pages

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Lock
import org.evolution.evolver.EvolverPage
import org.evolution.evolver.IconColor
import org.evolution.evolver.R

object LockScreenPage :
    EvolverPage(
        name = "LockScreen",
        titleRes = R.string.lock_screen_title,
        summaryRes = R.string.lock_screen_summary,
        icon = Icons.Outlined.Lock,
        iconColor = IconColor.Blue,
    )
