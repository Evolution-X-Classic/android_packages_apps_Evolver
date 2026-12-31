/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.evolution.evolver

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.android.settingslib.spa.framework.common.SettingsPageProvider
import com.android.settingslib.spa.framework.compose.HighlightBox
import com.android.settingslib.spa.framework.util.SESSION_BROWSE
import com.android.settingslib.spa.framework.util.appendSpaParams
import com.android.settingslib.spa.search.SearchablePage
import com.android.settingslib.spa.search.SearchablePage.SearchItem
import com.android.settingslib.spa.widget.preference.Preference
import com.android.settingslib.spa.widget.preference.PreferenceModel
import com.android.settingslib.spa.widget.ui.Category

object HomePage : SettingsPageProvider, SearchablePage {
    override val name = "Home"

    @Composable
    override fun Page(arguments: Bundle?) {
        EvolverScaffold(title = stringResource(R.string.app_name), isFirstLayerPage = true) {
            Category {
                for (page in EvolverPages.visible) {
                    HighlightBox(highlightItemKey = page.name) { PageEntry(page) }
                }
            }
        }
    }

    override fun getPageTitleForSearch(context: Context): String =
        context.getString(R.string.app_name)

    override fun getSearchItems(context: Context): List<SearchItem> =
        EvolverPages.visible.map {
            SearchItem(highlightItemKey = it.name, itemTitle = context.getString(it.titleRes))
        }
}

@Composable
private fun PageEntry(page: EvolverPage) {
    val context = LocalContext.current
    val summaryText = stringResource(page.summaryRes)
    Preference(
        object : PreferenceModel {
            override val title = stringResource(page.titleRes)
            override val summary = { summaryText }
            override val icon =
                @Composable { ColoredIcon(rememberVectorPainter(page.icon), page.iconColor) }
            override val onClick = { context.openPage(page) }
        }
    )
}

// In its own activity, like the pages of Settings, for the system's predictive back animation.
private fun Context.openPage(page: EvolverPage) {
    startActivity(
        Intent(this, EvolverActivity::class.java)
            .appendSpaParams(destination = page.name, sessionName = SESSION_BROWSE)
    )
}
