/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.evolution.evolver

import androidx.annotation.ColorRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import com.android.settingslib.spa.framework.theme.SettingsDimension

enum class IconColor(@param:ColorRes val foreground: Int, @param:ColorRes val background: Int) {
    BlueVariant(R.color.icon_blue_variant_fg, R.color.icon_blue_variant_bg),
    Blue(R.color.icon_blue_fg, R.color.icon_blue_bg),
    Pink(R.color.icon_pink_fg, R.color.icon_pink_bg),
    Orange(R.color.icon_orange_fg, R.color.icon_orange_bg),
    Yellow(R.color.icon_yellow_fg, R.color.icon_yellow_bg),
    Purple(R.color.icon_purple_fg, R.color.icon_purple_bg),
    Grey(R.color.icon_grey_fg, R.color.icon_grey_bg),
}

/** An icon on a colored circle, like the ones of the Settings homepage. */
@Composable
fun ColoredIcon(painter: Painter, color: IconColor) {
    Box(
        modifier =
            Modifier.size(SettingsDimension.itemIconContainerSizeSmall)
                .background(colorResource(color.background), CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = painter,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = colorResource(color.foreground),
        )
    }
}
