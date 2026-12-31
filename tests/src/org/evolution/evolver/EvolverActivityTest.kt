/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.evolution.evolver

import android.content.Context
import android.content.Intent
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createEmptyComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.android.settingslib.spa.framework.util.appendSpaParams
import org.evolution.evolver.pages.AboutPage
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class EvolverActivityTest {
    @get:Rule val composeTestRule = createEmptyComposeRule()

    private val context: Context = ApplicationProvider.getApplicationContext()

    @Test fun noDestination_opensHome() = assertOpens(destination = null, R.string.about_summary)

    @Test
    fun knownDestination_opensPage() =
        assertOpens(destination = AboutPage.name, R.string.about_website_title)

    @Test
    fun unknownDestination_opensHome() =
        assertOpens(destination = "DoesNotExist", R.string.about_summary)

    private fun assertOpens(destination: String?, textRes: Int) {
        val intent =
            Intent(context, EvolverActivity::class.java).appendSpaParams(destination = destination)
        ActivityScenario.launch<EvolverActivity>(intent).use {
            composeTestRule.onNodeWithText(context.getString(textRes)).assertIsDisplayed()
        }
    }
}
