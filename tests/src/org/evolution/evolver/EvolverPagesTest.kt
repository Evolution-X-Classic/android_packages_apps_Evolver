/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.evolution.evolver

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.common.truth.Truth.assertThat
import com.google.common.truth.Truth.assertWithMessage
import org.evolution.evolver.pages.AboutPage
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class EvolverPagesTest {
    private val context: Context = ApplicationProvider.getApplicationContext()

    @Test
    fun names_areUnique() {
        assertThat((EvolverPages.all + HomePage).map { it.name }).containsNoDuplicates()
    }

    @Test
    fun visible_onlyHasPagesWithItems() {
        assertThat(EvolverPages.visible).containsExactly(AboutPage)
    }

    @Test
    fun visiblePages_haveNoEmptySection() {
        for (page in EvolverPages.visible) {
            for (section in page.sections) {
                assertWithMessage(page.name).that(section.items).isNotEmpty()
            }
        }
    }

    @Test
    fun itemKeys_areUniqueWithinPage() {
        for (page in EvolverPages.all) {
            val keys = page.sections.flatMap { it.items }.map { it.key }
            assertWithMessage(page.name).that(keys).containsNoDuplicates()
        }
    }

    @Test
    fun hiddenPages_areNotSearchable() {
        val homeKeys = HomePage.getSearchItems(context).map { it.highlightItemKey }
        for (page in EvolverPages.all - EvolverPages.visible.toSet()) {
            assertWithMessage(page.name).that(page.getSearchItems(context)).isEmpty()
            assertThat(homeKeys).doesNotContain(page.name)
        }
    }
}
