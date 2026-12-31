/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.evolution.evolver.pages

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import com.android.settingslib.spa.widget.preference.Preference
import com.android.settingslib.spa.widget.preference.PreferenceModel
import com.android.settingslib.spa.widget.ui.SettingsIntro
import org.evolution.evolver.ColoredIcon
import org.evolution.evolver.EvolverItem
import org.evolution.evolver.EvolverPage
import org.evolution.evolver.EvolverSection
import org.evolution.evolver.IconColor
import org.evolution.evolver.R

private const val TAG = "AboutPage"
private const val LOGO_ASPECT_RATIO = 1080f / 240f

object AboutPage :
    EvolverPage(
        name = "About",
        titleRes = R.string.about_title,
        summaryRes = R.string.about_summary,
        icon = Icons.Outlined.Info,
        iconColor = IconColor.BlueVariant,
    ) {

    override val sections =
        listOf(
            EvolverSection(
                titleRes = R.string.about_links_category,
                items =
                    listOf(
                        link(
                            key = "website",
                            titleRes = R.string.about_website_title,
                            summaryRes = R.string.about_website_summary,
                            icon = { rememberVectorPainter(Icons.Outlined.Language) },
                            iconColor = IconColor.BlueVariant,
                            url = "https://evolution-x.org",
                        ),
                        link(
                            key = "source",
                            titleRes = R.string.about_source_title,
                            summaryRes = R.string.about_source_summary,
                            icon = { painterResource(R.drawable.ic_github) },
                            iconColor = IconColor.Grey,
                            url = "https://github.com/Evolution-X-Classic",
                        ),
                        link(
                            key = "discord",
                            titleRes = R.string.about_discord_title,
                            summaryRes = R.string.about_discord_summary,
                            icon = { painterResource(R.drawable.ic_discord) },
                            iconColor = IconColor.Purple,
                            url = "https://discord.gg/3qbSZHx",
                        ),
                        link(
                            key = "x",
                            titleRes = R.string.about_x_title,
                            summaryRes = R.string.about_x_summary,
                            icon = { painterResource(R.drawable.ic_x) },
                            iconColor = IconColor.Grey,
                            url = "https://x.com/EvolutionXROM",
                        ),
                    ),
            )
        )

    @Composable
    override fun Header() {
        EvolutionLogo()
        Box(Modifier.padding(horizontal = 24.dp, vertical = 8.dp)) {
            SettingsIntro(stringResource(R.string.about_intro))
        }
    }
}

// Not searchable: titles like "Website" say too little among the results of all of Settings.
private fun link(
    key: String,
    @StringRes titleRes: Int,
    @StringRes summaryRes: Int,
    icon: @Composable () -> Painter,
    iconColor: IconColor,
    url: String,
) =
    EvolverItem(key, titleRes, searchable = false) { title ->
        LinkPreference(title, stringResource(summaryRes), icon(), iconColor, url)
    }

@Composable
private fun EvolutionLogo() {
    Icon(
        painter = painterResource(R.drawable.evolution_logo),
        contentDescription = stringResource(R.string.logo_description),
        modifier = Modifier.fillMaxWidth().aspectRatio(LOGO_ASPECT_RATIO),
        tint = MaterialTheme.colorScheme.primary,
    )
}

@Composable
private fun LinkPreference(
    titleText: String,
    summaryText: String,
    painter: Painter,
    iconColor: IconColor,
    url: String,
) {
    val context = LocalContext.current
    Preference(
        object : PreferenceModel {
            override val title = titleText
            override val summary = { summaryText }
            override val icon = @Composable { ColoredIcon(painter, iconColor) }
            override val onClick = { context.openUrl(url) }
        }
    )
}

private fun Context.openUrl(url: String) {
    try {
        startActivity(Intent(Intent.ACTION_VIEW, url.toUri()))
    } catch (e: ActivityNotFoundException) {
        Log.w(TAG, "No app to open $url", e)
    }
}
