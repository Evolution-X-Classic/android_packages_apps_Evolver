/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.evolution.evolver

import android.content.Context
import android.os.Bundle
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import com.android.settingslib.spa.framework.common.SettingsPageProvider
import com.android.settingslib.spa.framework.compose.HighlightBox
import com.android.settingslib.spa.search.SearchablePage
import com.android.settingslib.spa.search.SearchablePage.SearchItem
import com.android.settingslib.spa.widget.ui.Category

/**
 * A row of an [EvolverPage].
 *
 * @param key identifies the row in search results, unique within its page.
 * @param searchable whether the row shows up in Settings search.
 * @param content draws the row, given its title.
 */
class EvolverItem(
    val key: String,
    @param:StringRes val titleRes: Int,
    val searchable: Boolean = true,
    val content: @Composable (title: String) -> Unit,
)

/** A group of rows, with an optional title. */
class EvolverSection(@param:StringRes val titleRes: Int? = null, val items: List<EvolverItem>)

/**
 * A page of Evolver. Its layout and its search entries both come from [sections]. A page without
 * any is hidden.
 *
 * @param name the navigation route, unique and stable.
 */
abstract class EvolverPage(
    override val name: String,
    @param:StringRes val titleRes: Int,
    @param:StringRes val summaryRes: Int,
    val icon: ImageVector,
    val iconColor: IconColor,
) : SettingsPageProvider, SearchablePage {

    open val sections: List<EvolverSection> = emptyList()

    /** Drawn above [sections]. */
    @Composable open fun Header() {}

    override fun isEnabled(arguments: Bundle?) = sections.isNotEmpty()

    @Composable
    override fun Page(arguments: Bundle?) {
        EvolverScaffold(title = stringResource(titleRes)) {
            Header()
            for (section in sections) {
                Category(title = section.titleRes?.let { stringResource(it) }) {
                    for (item in section.items) {
                        HighlightBox(highlightItemKey = item.key) {
                            item.content(stringResource(item.titleRes))
                        }
                    }
                }
            }
        }
    }

    override fun getPageTitleForSearch(context: Context): String = context.getString(titleRes)

    override fun getSearchItems(context: Context): List<SearchItem> =
        sections
            .flatMap { it.items }
            .filter { it.searchable }
            .map {
                SearchItem(highlightItemKey = it.key, itemTitle = context.getString(it.titleRes))
            }
}
