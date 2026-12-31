/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.evolution.evolver

import android.content.Context
import android.provider.SearchIndexablesContract.RawData
import androidx.core.database.getStringOrNull
import androidx.core.net.toUri
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.android.settingslib.spa.framework.common.getPageProvider
import com.android.settingslib.spa.search.decodeToSpaSearchLandingKey
import com.google.common.truth.Truth.assertThat
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class EvolverSearchTest {
    private val context: Context = ApplicationProvider.getApplicationContext()

    @Test
    fun queryDynamicRawData_everyRowOpensAPage() {
        val uri = "content://org.evolution.evolver.tests/settings/dynamic_indexables_raw".toUri()
        val titles = mutableListOf<String?>()

        context.contentResolver.query(uri, null, null, null)!!.use { cursor ->
            fun column(name: String) = cursor.getStringOrNull(cursor.getColumnIndexOrThrow(name))
            while (cursor.moveToNext()) {
                titles += column(RawData.COLUMN_TITLE)
                assertThat(column(RawData.COLUMN_INTENT_ACTION))
                    .isEqualTo(EvolverSearchIndexablesProvider.ACTION_SEARCH_LANDING)
                val key = decodeToSpaSearchLandingKey(column(RawData.COLUMN_KEY)!!)!!
                assertThat(getPageProvider(key.spaPage.destination)).isNotNull()
            }
        }

        assertThat(titles).containsExactly(context.getString(R.string.about_title))
    }
}
