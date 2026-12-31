/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.evolution.evolver

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.CompositionLocalProvider
import com.android.settingslib.spa.framework.common.getPageProvider
import com.android.settingslib.spa.framework.compose.LocalNavController
import com.android.settingslib.spa.framework.compose.NavControllerWrapper
import com.android.settingslib.spa.framework.theme.SettingsTheme
import com.android.settingslib.spa.framework.util.KEY_DESTINATION
import com.android.settingslib.spa.framework.util.KEY_HIGHLIGHT_ITEM_KEY

/**
 * Shows a single page, [HomePage] unless the intent names another one. Not a BrowseActivity of SPA,
 * as that fades in every page that it opens with.
 */
class EvolverActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // The search index can hold pages that are gone or hidden, open the home page for those.
        val page =
            intent.getStringExtra(KEY_DESTINATION)?.let(::getPageProvider)?.takeIf {
                it.isEnabled(arguments = null)
            } ?: HomePage
        val navController = PageNavController(intent.getStringExtra(KEY_HIGHLIGHT_ITEM_KEY))
        setContent {
            CompositionLocalProvider(LocalNavController provides navController) {
                SettingsTheme { page.Page(arguments = null) }
            }
        }
    }

    private inner class PageNavController(private var highlightItemKey: String?) :
        NavControllerWrapper {
        // Pages open in their own activity, see HomePage.
        override fun navigate(route: String, popUpCurrent: Boolean) = Unit

        override fun navigateBack() = onBackPressedDispatcher.onBackPressed()

        override fun isHighLightItem(highlightItemKey: String): Boolean {
            if (this.highlightItemKey != highlightItemKey) return false
            // Only highlight once.
            this.highlightItemKey = null
            return true
        }
    }
}
