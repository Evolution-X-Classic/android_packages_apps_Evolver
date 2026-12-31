/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.evolution.evolver.pages

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Notifications
import org.evolution.evolver.EvolverPage
import org.evolution.evolver.IconColor
import org.evolution.evolver.R

object NotificationsPage :
    EvolverPage(
        name = "Notifications",
        titleRes = R.string.notifications_title,
        summaryRes = R.string.notifications_summary,
        icon = Icons.Outlined.Notifications,
        iconColor = IconColor.Pink,
    )
