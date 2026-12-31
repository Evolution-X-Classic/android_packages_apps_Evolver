/*
 * SPDX-FileCopyrightText: The Evolution X Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.evolution.evolver

import android.content.Intent
import android.os.Bundle
import com.android.settingslib.spa.framework.util.SESSION_SEARCH
import com.android.settingslib.spa.framework.util.appendSpaParams
import com.android.settingslib.spa.search.SpaSearchLandingActivity

/** Opens the page of a Settings search result and highlights its row. */
class EvolverSearchLandingActivity : SpaSearchLandingActivity() {
    // This only opens pages of EvolverActivity, which is exported anyway.
    override fun isValidCall() = true

    override fun startSpaPage(destination: String, highlightItemKey: String) {
        startActivity(
            Intent(this, EvolverActivity::class.java)
                .appendSpaParams(
                    destination = destination,
                    highlightItemKey = highlightItemKey,
                    sessionName = SESSION_SEARCH,
                )
        )
    }

    // The base class throws here, and any app can send a key that names a fragment.
    override fun startFragment(fragmentName: String, arguments: Bundle) {}
}
