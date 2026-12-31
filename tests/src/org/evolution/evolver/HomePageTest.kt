/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.evolution.evolver

import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.android.settingslib.spa.framework.util.KEY_DESTINATION
import com.google.common.truth.Truth.assertThat
import org.evolution.evolver.pages.AboutPage
import org.evolution.evolver.pages.ThemesPage
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class HomePageTest {
    @get:Rule val composeTestRule = createComposeRule()

    private val context: Context = ApplicationProvider.getApplicationContext()
    private var startedIntent: Intent? = null
    private val fakeContext =
        object : ContextWrapper(context) {
            override fun startActivity(intent: Intent) {
                startedIntent = intent
            }
        }

    @Before
    fun setUp() {
        composeTestRule.setContent {
            CompositionLocalProvider(LocalContext provides fakeContext) {
                HomePage.Page(arguments = null)
            }
        }
    }

    @Test
    fun visiblePage_isDisplayed() {
        composeTestRule.onNodeWithText(context.getString(AboutPage.titleRes)).assertIsDisplayed()
    }

    @Test
    fun hiddenPage_doesNotExist() {
        composeTestRule.onNodeWithText(context.getString(ThemesPage.titleRes)).assertDoesNotExist()
    }

    @Test
    fun onClick_opensPage() {
        composeTestRule.onNodeWithText(context.getString(AboutPage.titleRes)).performClick()

        assertThat(startedIntent!!.component!!.className)
            .isEqualTo(EvolverActivity::class.java.name)
        assertThat(startedIntent!!.getStringExtra(KEY_DESTINATION)).isEqualTo(AboutPage.name)
    }
}
