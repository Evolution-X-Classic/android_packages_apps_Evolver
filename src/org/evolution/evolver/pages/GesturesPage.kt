/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.evolution.evolver.pages

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Gesture
import org.evolution.evolver.EvolverPage
import org.evolution.evolver.IconColor
import org.evolution.evolver.R

object GesturesPage :
    EvolverPage(
        name = "Gestures",
        titleRes = R.string.gestures_title,
        summaryRes = R.string.gestures_summary,
        icon = Icons.Outlined.Gesture,
        iconColor = IconColor.Yellow,
    )
